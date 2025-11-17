package com.hcl.ecommerce.util;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.hcl.ecommerce.entity.Payment;
import com.hcl.ecommerce.payload.PaymentDTO;

@Component
public class PaymentConverter {
	@Autowired
	private ModelMapper modelMapper;

	public PaymentDTO convertToResponseDto(Payment payment) {
	    return modelMapper.map(payment, PaymentDTO.class);
	}

	public Payment convertToEntity(PaymentDTO paymentRequest) {
	    return modelMapper.map(paymentRequest, Payment.class);
	}
}
