package com.copyright.work.mapper;

import com.copyright.registration.Dto.RegistrationDto;
import com.copyright.registration.entity.User;
import com.copyright.work.entity.DurationEnum;
import com.copyright.work.entity.Work;

public class WorkMapper {

    public static String workIdGenerator(){

        String prefix = "WRK";
        // Get the current timestamp
        long timestamp = System.currentTimeMillis();
        // Convert timestamp to a unique string using Base62 encoding
        String uniquePart = encodeBase62(timestamp);
        // Combine prefix with unique part
        return prefix + uniquePart;
    }

    private static String encodeBase62(long value) {
        final String base62Chars = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        StringBuilder encoded = new StringBuilder();

        while (value > 0) {
            int remainder = (int) (value % 62);
            encoded.insert(0, base62Chars.charAt(remainder));
            value /= 62;
        }
        return encoded.toString();
    }
    public static Work mapToWork(RegistrationDto registrationDto, Work work, User user){

        work.setCopyrightOwner(registrationDto.getWork().getCopyrightOwner());
        work.setTitleOfWork(registrationDto.getWork().getTitleOfWork());
        work.setAdditionalInformation(registrationDto.getWork().getAdditionalInformation());
        work.setDurationYears(DurationEnum.valueOf((String)registrationDto.getWork().getDurationYears()));

        return work;
    }
}
