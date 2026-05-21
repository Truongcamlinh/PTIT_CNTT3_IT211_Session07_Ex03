package com.ex03.aspect;

import com.ex03.exception.InvalidOtpException;
import com.ex03.exception.OtpRequiredException;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {

    private static final String VALID_OTP = "123456";

    @Before("@annotation(com.ex03.annotation.RequiresOTP)")
    public void checkOtp(JoinPoint joinPoint) {
        String otp = findOtpArgument(joinPoint.getArgs());

        if (otp == null || otp.trim().isEmpty()) {
            throw new OtpRequiredException("OTP không được để trống");
        }

        if (!verifyOtp(otp)) {
            throw new InvalidOtpException("OTP không hợp lệ");
        }
    }

    private String findOtpArgument(Object[] args) {
        for (Object arg : args) {
            if (arg instanceof String value) {
                if (value.matches("\\d{6}") || value.trim().isEmpty()) {
                    return value;
                }
            }
        }
        return null;
    }

    private boolean verifyOtp(String otp) {
        return VALID_OTP.equals(otp);
    }
}