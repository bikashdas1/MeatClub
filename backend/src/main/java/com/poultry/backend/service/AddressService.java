package com.poultry.backend.service;

import com.poultry.backend.entity.Address;
import com.poultry.backend.entity.User;
import com.poultry.backend.repository.AddressRepository;
import com.poultry.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AddressService {

    private final AddressRepository addressRepo;
    private final UserRepository userRepo;

    public AddressService(AddressRepository addressRepo, UserRepository userRepo) {
        this.addressRepo = addressRepo;
        this.userRepo = userRepo;
    }

    public Address addAddress(UUID userId, Address address) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        address.setUser(user);
        address.setCreatedAt(LocalDateTime.now());

        return addressRepo.save(address);
    }

    public List<Address> getUserAddresses(UUID userId) {
        return addressRepo.findByUserId(userId);
    }

    public void deleteAddress(UUID addressId) {
        addressRepo.deleteById(addressId);
    }
}