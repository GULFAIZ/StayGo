package com.staygo.staygo;

import java.util.List;
import java.util.Set;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.staygo.staygo.exception.InvalidRequestException;

@Service
public class HotelService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "location", "price");
    private static final int MAX_PAGE_SIZE = 50;

    private final HotelRepository hotelRepository;

    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }

    // Validates paging and sorting input, then builds the Pageable
    private Pageable buildPageable(int page, int size, String sortBy, String direction) {
        if (page < 0) {
            throw new InvalidRequestException("Page must be 0 or greater");
        }
        if (size < 1 || size > MAX_PAGE_SIZE) {
            throw new InvalidRequestException("Size must be between 1 and " + MAX_PAGE_SIZE);
        }
        if (!ALLOWED_SORT_FIELDS.contains(sortBy)) {
            throw new InvalidRequestException(
                    "Invalid sortBy field '" + sortBy + "'. Allowed: " + ALLOWED_SORT_FIELDS);
        }

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        return PageRequest.of(page, size, sort);
    }

    public Page<Hotel> searchHotels(String location, Double minPrice, Double maxPrice,
                                    int page, int size, String sortBy, String direction) {

        Specification<Hotel> spec = HotelSpecification.hasLocation(location)
                .and(HotelSpecification.priceAtLeast(minPrice))
                .and(HotelSpecification.priceAtMost(maxPrice));

        return hotelRepository.findAll(spec, buildPageable(page, size, sortBy, direction));
    }

    public Page<Hotel> getHotels(int page, int size, String sortBy, String direction) {
        return hotelRepository.findAll(buildPageable(page, size, sortBy, direction));
    }

    public List<Hotel> searchHotels(String location) {
        Specification<Hotel> spec = HotelSpecification.hasLocation(location);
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