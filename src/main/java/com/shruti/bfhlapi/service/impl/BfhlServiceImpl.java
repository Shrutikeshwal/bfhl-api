package com.shruti.bfhlapi.service.impl;

import com.shruti.bfhlapi.dto.BfhlRequest;
import com.shruti.bfhlapi.dto.BfhlResponse;
import com.shruti.bfhlapi.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "shruti_keshwal_20032006";
    private static final String EMAIL = "shrutikeshwal230982@acropolis.in";
    private static final String ROLL_NUMBER = "0827CS231251";

    @Override
    public BfhlResponse processBfhlData(BfhlRequest request) {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        int sum = 0;

        if (request.getData() != null) {
            for (String item : request.getData()) {
                if (item == null) continue;

                if (item.matches("\\d+")) {
                    int num = Integer.parseInt(item);
                    sum += num;
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                } else if (item.matches("[a-zA-Z]+")) {
                    alphabets.add(item.toUpperCase());
                } else {
                    specialCharacters.add(item);
                }
            }
        }

        String joinedAlphabets = String.join("", alphabets);
        String reversed = new StringBuilder(joinedAlphabets).reverse().toString();
        StringBuilder concatString = new StringBuilder();
        
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                concatString.append(Character.toUpperCase(c));
            } else {
                concatString.append(Character.toLowerCase(c));
            }
        }

        return BfhlResponse.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(sum))
                .concatString(concatString.toString())
                .build();
    }
}
