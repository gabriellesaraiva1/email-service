package com.gabi.email_service.infra.ses;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.model.*;
import com.gabi.email_service.adapters.EmailSenderGateway;
import com.gabi.email_service.core.exception.EmailServiceException;
import org.springframework.stereotype.Service;

@Service
public class SesEmailSender implements EmailSenderGateway {

    private final AmazonSimpleEmailService amazonSimpleEmailService;

    public SesEmailSender(AmazonSimpleEmailService amazonSimpleEmailService) {
        this.amazonSimpleEmailService = amazonSimpleEmailService;
    }

    @Override
    public void sendEmail(String to, String subject, String body) {
        try {
            SendEmailRequest request = new SendEmailRequest()
                    .withDestination(
                            new Destination().withToAddresses(to)
                    )
                    .withMessage(
                            new Message()
                                    .withSubject(new Content(subject))
                                    .withBody(
                                            new Body().withText(new Content(body))
                                    )
                    )
                    .withSource("gabriellesaraiva31@gmail.com");

            amazonSimpleEmailService.sendEmail(request);

        } catch (AmazonServiceException exception) {
            throw new EmailServiceException(
                    "Failure while sending email",
                    exception
            );
        }
    }
}

