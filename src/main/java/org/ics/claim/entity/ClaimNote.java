package org.ics.claim.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "claim_notes")
public class ClaimNote
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long noteId;
    @ManyToOne
    @JoinColumn(name = "claim_id")
    private Claims claim;
    private String noteText;
    private String addedBy;
    private LocalDateTime createdAt;

    public ClaimNote() {
    }

    public ClaimNote(Claims claim, String noteText, String addedBy) {
        this.claim = claim;
        this.noteText = noteText;
        this.addedBy = addedBy;
    }

    public Long getNoteId() {
        return noteId;
    }
    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }
    public Claims getClaim() {
        return claim;
    }
    public void setClaim(Claims claim) {
        this.claim = claim;
    }
    public String getNoteText() {
        return noteText;
    }
    public void setNoteText(String noteText) {
        this.noteText = noteText;
    }
    public String getAddedBy() {
        return addedBy;
    }
    public void setAddedBy(String addedBy) {
        this.addedBy = addedBy;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

}
