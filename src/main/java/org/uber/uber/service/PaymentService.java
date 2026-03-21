package org.uber.uber.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.uber.uber.enums.PaymentStatus;
import org.uber.uber.exception.PaymentFailedException;
import org.uber.uber.model.Payment;
import org.uber.uber.model.Ride;
import org.uber.uber.repository.PaymentRepository;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;

    @Transactional
    public Payment makePayment(Ride ride, double amount) {
        Payment payment = new Payment();
        payment.setRide(ride);
        payment.setAmount(amount);

        if(Math.abs(amount - ride.getFare()) > 0.01) {
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepository.save(payment);
            throw new PaymentFailedException("payment amount" + amount + "does not match the fare" + ride.getFare());
        }
        payment.setStatus(PaymentStatus.SUCCESS);
        return paymentRepository.save(payment);
    }
}
