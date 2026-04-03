package com.copyright.registration.mapper;

import com.copyright.registration.Dto.RegistrationDto;
import com.copyright.registration.entity.CopyrightApplication;
import com.copyright.registration.entity.PaymentOld;
import com.copyright.registration.entity.User;

public class PaymentMapper {

    public static PaymentOld mapToPayment(RegistrationDto registrationDto, PaymentOld payment, CopyrightApplication application, User user){

        payment.setApplication(application);
        payment.setUser(user);

        return payment;
    }
}
