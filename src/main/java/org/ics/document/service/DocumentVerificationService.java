package org.ics.document.service;

import org.ics.claim.entity.ClaimNote;
import org.ics.claim.entity.Claims;
import org.ics.claim.enums.ClaimStatus;
import org.ics.claim.repository.claimNoteRepository.ClaimNoteRepository;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.claim.service.ClaimsService;
import org.ics.document.entity.ClaimDocument;
import org.ics.document.repository.ClaimDocumentRepository;
import org.ics.workflow.service.WorkflowService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentVerificationService {
    private final ClaimDocumentRepository claimDocumentRepository;
    private final ClaimsRepository claimsRepository;
    private final WorkflowService workflowService;
    private final ClaimsService claimsService;
    private final ClaimNoteRepository claimNoteRepository;

    public DocumentVerificationService(ClaimDocumentRepository claimDocumentRepository, ClaimsRepository claimsRepository, WorkflowService workflowService, ClaimsService claimsService, ClaimNoteRepository claimNoteRepository) {
        this.claimDocumentRepository = claimDocumentRepository;
        this.claimsRepository = claimsRepository;
        this.workflowService = workflowService;
        this.claimsService = claimsService;
        this.claimNoteRepository = claimNoteRepository;
    }

    public void verifyDocuments(Long claimId) {
        List<ClaimDocument> documents = claimDocumentRepository.findByClaimId(claimId);

        Claims claim = claimsRepository.findById(claimId).orElseThrow(() ->
                                new RuntimeException(
                                        "Claim not found"));

        boolean hospitalBillFound = false;
        boolean dischargeSummaryFound = false;
        boolean prescriptionFound = false;
        if(!documents.isEmpty())
        {
            workflowService.updateWorkflow(
                    claim,
                    ClaimStatus.DOCUMENT_VERIFICATION_IN_PROGRESS.name(),
                    "Document Verification Started",
                    "System"
            );
            for (ClaimDocument doc : documents) {

                if (doc.getFileData() == null || doc.getFileData().length == 0) {
                    ClaimNote note = new ClaimNote();
                    note.setClaim(claim);
                    note.setNoteText("Document " + doc.getDocumentType() + " is empty or corrupted.");
                    note.setAddedBy("System");
                    claimNoteRepository.save(note);
                    continue;
                }

                switch (doc.getDocumentType())
                {

                    case "HOSPITAL_BILL":
                        hospitalBillFound = true;
                        break;

                    case "DISCHARGE_SUMMARY":
                        dischargeSummaryFound = true;
                        break;

                    case "PRESCRIPTION":
                        prescriptionFound = true;
                        break;
                }
            }

            boolean isAllDocumentsValid = hospitalBillFound && dischargeSummaryFound && prescriptionFound;

            if (isAllDocumentsValid) {

                workflowService.updateWorkflow(
                        claim,
                        ClaimStatus.DOCUMENT_VERIFIED.name(),
                        "Document Verification Completed",
                        "System"
                );

                claimsService.updateClaimStatus(
                        claim,
                        ClaimStatus.DOCUMENT_VERIFIED.name(),
                        "System",
                        "All documents verified"
                );

            } else {

                workflowService.updateWorkflow(
                        claim,
                        ClaimStatus.REJECTED.name(),
                        "Document Verification Failed",
                        "System"
                );

                claimsService.updateClaimStatus(
                        claim,
                        ClaimStatus.REJECTED.name(),
                        "System",
                        "Required documents missing"
                );
            }

        }

    }

}
