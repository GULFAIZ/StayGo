package com.staygo.staygo;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;

@Service
public class HotelService {

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }
    public Page<Hotel> getHotels(int page, int size, String sortBy, String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return hotelRepository.findAll(pageable);
    }

    public List<Hotel> searchHotels(String location) {

        Specification<Hotel> spec =
                HotelSpecification.hasLocation(location);

        return hotelRepository.findAll(spec);
    }

    public List<Hotel> getHotels() {
        return hotelRepository.findAll();
    }
    public List<Hotel> getHotelsByLocation(String location) {
        return hotelRepository.findByLocation(location);
    }
    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
    public void deleteHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException(
                        "Hotel not found with id: " + id));

        hotelRepository.delete(hotel);
    }
    public Hotel getHotelById(Long id) {
        return hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException(
                        "Hotel not found with id: " + id));
    }
    public Hotel updateHotel(Long id, Hotel updatedHotel) {
        Hotel existingHotel = hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException(
                        "Hotel not found with id: " + id));

        existingHotel.setName(updatedHotel.getName());
        existingHotel.setLocation(updatedHotel.getLocation());
        existingHotel.setPrice(updatedHotel.getPrice());

        return hotelRepository.save(existingHotel);
    }
}