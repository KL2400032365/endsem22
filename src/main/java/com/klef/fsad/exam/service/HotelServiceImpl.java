package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Hotel;
import com.klef.fsad.exam.repository.HotelRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;

    public HotelServiceImpl(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    @Override
    public Hotel addHotel(Hotel hotel) {
        if (hotel.getHotelId() == null) {
            throw new IllegalArgumentException("Hotel ID must be provided and cannot be null.");
        }
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotel(Long id, Hotel hotel) {
        Optional<Hotel> existing = hotelRepository.findById(id);
        if (existing.isEmpty()) {
            throw new IllegalArgumentException("Hotel with ID " + id + " not found.");
        }

        Hotel hotelToUpdate = existing.get();
        hotelToUpdate.setName(hotel.getName());
        hotelToUpdate.setDate(hotel.getDate());
        hotelToUpdate.setStatus(hotel.getStatus());
        hotelToUpdate.setLocation(hotel.getLocation());
        hotelToUpdate.setRating(hotel.getRating());
        hotelToUpdate.setPricePerNight(hotel.getPricePerNight());
        hotelToUpdate.setDescription(hotel.getDescription());

        return hotelRepository.save(hotelToUpdate);
    }

    @Override
    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }
}
