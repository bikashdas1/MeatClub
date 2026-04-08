package com.poultry.backend.controller;

import com.poultry.backend.entity.Address;
import com.poultry.backend.service.AddressService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

    private final AddressService service;

    public AddressController(AddressService service) {
        this.service = service;
    }

    @PostMapping("/{userId}")
    public Address addAddress(@PathVariable UUID userId,
                              @RequestBody Address address) {
        return service.addAddress(userId, address);
    }

    @GetMapping("/{userId}")
    public List<Address> getAddresses(@PathVariable UUID userId) {
        return service.getUserAddresses(userId);
    }

    @DeleteMapping("/{addressId}")
    public String deleteAddress(@PathVariable UUID addressId) {
        service.deleteAddress(addressId);
        return "Address deleted";
    }
}