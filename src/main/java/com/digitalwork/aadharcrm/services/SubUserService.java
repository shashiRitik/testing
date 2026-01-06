package com.digitalwork.aadharcrm.services;

import com.digitalwork.aadharcrm.dtos.CreateSubUserDto;
import com.digitalwork.aadharcrm.dtos.SubUserResponseDto;
import com.digitalwork.aadharcrm.entities.CoinTransaction;
import com.digitalwork.aadharcrm.mapper.SubUserMapper;
import com.digitalwork.aadharcrm.repositories.CoinTransactionRepository;
import com.digitalwork.aadharcrm.repositories.SubUserRepository;
import com.digitalwork.aadharcrm.repositories.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class SubUserService {

  private final UserRepository userRepository;
  private final SubUserRepository  subUserRepository;
  private final CoinTransactionRepository  coinTransactionRepository;
    private final SubUserMapper subUserMapper;

    @Transactional
    public SubUserResponseDto createSubUser(CreateSubUserDto dto) {

        var subUser = subUserMapper.toRequest(dto);

        ObjectMapper mapper = new ObjectMapper();

        if (dto.getProofs() != null) {
            subUser.setProofs(mapper.writeValueAsString(dto.getProofs()));
        }

        if (dto.getFingerprints() != null) {
            subUser.setFingerprints(mapper.writeValueAsString(dto.getFingerprints()));
        }


        // 1️⃣ Retailer fetch karo
        var  retailer = userRepository.findById(dto.getRetailerId())
                .orElseThrow(() -> new RuntimeException("Retailer not found"));

        // 2️⃣ Check coin balance
        if (retailer.getCoins() < dto.getCost()) {
            throw new RuntimeException("Not enough coins");
        }

        // 3️⃣ Retailer ke coins deduct karo
        retailer.setCoins(retailer.getCoins() - dto.getCost());
        userRepository.save(retailer);

         subUser.setStatus("IN_PROGRESS");
         subUser.setRetailer(retailer);
         subUser.setAppliedBy(retailer);

        var savedUser = subUserRepository.save(subUser);

        // 5️⃣ Add DEBIT transaction
        CoinTransaction tx = new CoinTransaction();
        tx.setRetailer(retailer);
        tx.setAmount(dto.getCost());
        tx.setType("DEBIT");
        tx.setReference("SubUser creation: " + dto.getUserType());
        tx.setCreatedBy(retailer);  // retailer created this

        coinTransactionRepository.save(tx);

       return subUserMapper.toDto(savedUser);
    }
}
