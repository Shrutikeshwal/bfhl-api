package com.shruti.bfhlapi.service;

import com.shruti.bfhlapi.dto.BfhlRequest;
import com.shruti.bfhlapi.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processBfhlData(BfhlRequest request);
}
