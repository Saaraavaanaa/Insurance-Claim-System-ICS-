package org.ics.payment.repository;

import org.ics.payment.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentsRepository extends JpaRepository<Payments, Long>
{
}
