package com.bluewall.customer.service;

import com.bluewall.customer.dto.AddressDTO;
import com.bluewall.customer.entity.UserAddress;
import com.bluewall.customer.exception.BusinessException;
import com.bluewall.customer.repository.UserAddressRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class AddressService {

    @Inject
    UserAddressRepository addressRepository;

    public List<AddressDTO> getUserAddresses(String userId) {
        return addressRepository.findByUserId(userId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AddressDTO addAddress(String userId, AddressDTO dto) {
        UserAddress address = new UserAddress();
        address.setUserId(userId);
        address.setLine1(dto.getLine1());
        address.setLine2(dto.getLine2());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        address.setCountry(dto.getCountry() != null ? dto.getCountry() : "India");
        address.setType(dto.getType() != null
                ? UserAddress.AddressType.valueOf(dto.getType().toUpperCase())
                : UserAddress.AddressType.SHIPPING);
        address.setIsDefault(dto.getIsDefault() != null ? dto.getIsDefault() : false);

        if (address.getIsDefault()) {
            addressRepository.clearDefaultsForUser(userId);
        }

        addressRepository.persist(address);
        return toDTO(address);
    }

    @Transactional
    public AddressDTO updateAddress(String userId, String addressId, AddressDTO dto) {
        UserAddress address = addressRepository.findByIdOptional(addressId)
                .orElseThrow(() -> new BusinessException("Address not found"));

        if (!address.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        address.setLine1(dto.getLine1());
        address.setLine2(dto.getLine2());
        address.setCity(dto.getCity());
        address.setState(dto.getState());
        address.setPostalCode(dto.getPostalCode());
        address.setCountry(dto.getCountry());
        if (dto.getType() != null) {
            address.setType(UserAddress.AddressType.valueOf(dto.getType().toUpperCase()));
        }

        if (dto.getIsDefault() != null && dto.getIsDefault()) {
            addressRepository.clearDefaultsForUser(userId);
            address.setIsDefault(true);
        }

        addressRepository.persist(address);
        return toDTO(address);
    }

    @Transactional
    public void deleteAddress(String userId, String addressId) {
        UserAddress address = addressRepository.findByIdOptional(addressId)
                .orElseThrow(() -> new BusinessException("Address not found"));

        if (!address.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        addressRepository.delete(address);
    }

    @Transactional
    public void setDefaultAddress(String userId, String addressId) {
        UserAddress address = addressRepository.findByIdOptional(addressId)
                .orElseThrow(() -> new BusinessException("Address not found"));

        if (!address.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        addressRepository.clearDefaultsForUser(userId);
        address.setIsDefault(true);
        addressRepository.persist(address);
    }

    private AddressDTO toDTO(UserAddress address) {
        AddressDTO dto = new AddressDTO();
        dto.setAddressId(address.getAddressId());
        dto.setLine1(address.getLine1());
        dto.setLine2(address.getLine2());
        dto.setCity(address.getCity());
        dto.setState(address.getState());
        dto.setPostalCode(address.getPostalCode());
        dto.setCountry(address.getCountry());
        dto.setType(address.getType() != null ? address.getType().name() : null);
        dto.setIsDefault(address.getIsDefault());
        return dto;
    }
}
