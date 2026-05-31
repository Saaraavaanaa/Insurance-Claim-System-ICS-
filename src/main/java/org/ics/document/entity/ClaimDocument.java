package org.ics.document.entity;
import org.springframework.data.annotation.Id;
import jakarta.persistence.PrePersist;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "claim_documents")
public class ClaimDocument
{
    @Id
    private String documentId;
    private Long claimId;
    private String documentType;
    private byte[] fileData;
    private String fileName;
    private String contentType;
    private LocalDateTime createdAt;

    public ClaimDocument() {
    }

    public ClaimDocument(Long claimId, String documentType, byte[] fileData, String fileName, String contentType) {
        this.claimId = claimId;
        this.documentType = documentType;
        this.fileData = fileData;
        this.fileName = fileName;
        this.contentType = contentType;
    }

    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }

    public Long getClaimId() {
        return claimId;
    }

    public void setClaimId(Long claimId) {
        this.claimId = claimId;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public byte[] getFileData() {
        return fileData;
    }

    public void setFileData(byte[] fileData) {
        this.fileData = fileData;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

     public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
