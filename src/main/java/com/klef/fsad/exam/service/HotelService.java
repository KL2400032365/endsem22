package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Hotel;
import java.util.List;
import java.util.Optional;

public interface HotelService {
    Hotel addHotel(Hotel hotel);
    Hotel updateHotel(Long id, Hotel hotel);
    Optional<Hotel> getHotelById(Long id);
    List<Hotel> getAllHotels();
}
