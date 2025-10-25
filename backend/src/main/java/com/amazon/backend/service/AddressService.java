package com.amazon.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.amazon.backend.entity.Address;
import com.amazon.backend.exception.AddressNotFoundException;
import com.amazon.backend.pojo.AddressAddApiData;
import com.amazon.backend.repository.AddressRepository;

@Service
public class AddressService {
	@Autowired
	private AddressRepository addressRepository;
	
	public Address address(AddressAddApiData apiData) {
		
		Address address=new Address();
		address.setUserId(apiData.getUserId());
		address.setAddressLine1(apiData.getAddressLine1());
		address.setAddressLine2(apiData.getAddressLine2());
		address.setCity(apiData.getCity());
		address.setState(apiData.getState());
		address.setPinCode(apiData.getPinCode());
		address.setCountry(apiData.getCountry());
		address.setLatitude(apiData.getLatitude());
		address.setLongitude(apiData.getLongitude());
		address.setIsDefault(apiData.getIsDefault());
		address.setAddressType(apiData.getAddressType());
		
		return addressRepository.save(address);
		
		
	}
	
	
	public List<Address> getAddresses(int userId) {
		List<Address> addresses=addressRepository.findByUserId(userId);
		return addresses;
	}

	@Transactional
	public void deleteAddress(int userId,int addressId) {
		Optional<Address> dbOptional=addressRepository.findByUserIdAndAddressId(userId, addressId);
		if(dbOptional.isEmpty()) {
			throw new AddressNotFoundException("There is no address with that id", userId, addressId);
		}
		addressRepository.deleteById(addressId);
	}
	
	
}
