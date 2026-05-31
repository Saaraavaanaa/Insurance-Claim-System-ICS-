package org.ics.document.service;

import org.ics.claim.entity.Claims;
import org.ics.claim.repository.claimRepository.ClaimsRepository;
import org.ics.document.dto.DocumentResponse;
import org.ics.document.entity.ClaimDocument;
import org.ics.document.repository.ClaimDocumentRepository;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class DocumentService
{
    private final ClaimDocumentRepository repository;
    private final ClaimsRepository claimsRepository;

    public DocumentService(ClaimDocumentRepository repository, ClaimsRepository claimsRepository) {
        this.repository = repository;
        this.claimsRepository = claimsRepository;
    }

    public DocumentResponse uploadDocument(Long claimId, org.springframework.web.multipart.MultipartFile hospitalBill, org.springframework.web.multipart.MultipartFile dischargeSummary, org.springframework.web.multipart.MultipartFile prescription)
    {
        Claims claim = claimsRepository.findById(claimId).orElseThrow(() ->
                new RuntimeException(
                        "Claim ID not found"));
        if (repository.existsByClaimId(claimId)) {
            throw new RuntimeException(
                    "Documents already uploaded for claim: " + claimId);
        }
        try {
            ClaimDocument document1 =saveDocument(claimId, hospitalBill, "HOSPITAL_BILL");
            ClaimDocument document2 = saveDocument(claimId, dischargeSummary, "DISCHARGE_SUMMARY");
            ClaimDocument document3 = saveDocument(claimId, prescription, "PRESCRIPTION");
            System.out.println(document1.getDocumentId());
            String doc1Id = document1.getDocumentId();
            String doc2Id = document2.getDocumentId();
            String doc3Id = document3.getDocumentId();

            return new DocumentResponse(doc1Id, doc2Id, doc3Id);


        } catch (IOException e) {
            throw new RuntimeException("Failed to upload documents", e);
        }


    }
    private ClaimDocument saveDocument(Long claimId, MultipartFile file, String documentType) throws IOException {
        ClaimDocument document =
                new ClaimDocument();

        document.setClaimId(claimId);

        document.setDocumentType(documentType);

        document.setFileName(
                file.getOriginalFilename());

        document.setContentType(
                file.getContentType());

        document.setFileData(
                file.getBytes());

        return repository.save(document);
    }
}
