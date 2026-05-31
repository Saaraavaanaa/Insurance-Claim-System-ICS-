package org.ics.document.controller;

import org.ics.async.ClaimWorkflowProcessor;
import org.ics.common.Status;
import org.ics.document.dto.DocumentResponse;
import org.ics.document.service.DocumentService;
import org.ics.dto.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/ics/v1")
public class DocumentController
{
    private final DocumentService documentService;
    private final ClaimWorkflowProcessor claimWorkflowProcessor;

    public DocumentController(DocumentService documentService, ClaimWorkflowProcessor claimWorkflowProcessor) {
        this.documentService = documentService;
        this.claimWorkflowProcessor = claimWorkflowProcessor;
    }

    @PostMapping(value = "/documents/claims/{claimId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<DocumentResponse>> uploadDocument(
            @PathVariable Long claimId,
            @RequestParam("hospitalBill") MultipartFile hospitalBill,
            @RequestParam("dischargeSummary") MultipartFile dischargeSummary,
            @RequestParam("prescription") MultipartFile prescription
    )

    {
        DocumentResponse response = documentService.uploadDocument(claimId, hospitalBill, dischargeSummary, prescription);
        return ResponseEntity.status(201).body(new ApiResponse<>(Status.SUCCESS, "Document Uploaded Successfully", response));
    }
}
