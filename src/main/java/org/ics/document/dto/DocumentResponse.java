package org.ics.document.dto;

public record DocumentResponse(
        String document_hospitalBill,
        String document_dischargeSummary,
        String document_prescription
)
{
}
