
package com.staygo.staygo;

import org.springframework.data.jpa.domain.Specification;

public class HotelSpecification {

    public static Specification<Hotel> hasLocation(String location) {

        return (root, query, cb) ->
                (location == null || location.isBlank())
                        ? null
                        : cb.like(cb.lower(root.get("location")), "%" + location.trim().toLowerCase() + "%");
    }
    public static Specification<Hotel> priceAtLeast(Double minPrice) {
        return (root, query, cb) ->
                minPrice == null ? null : cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }
    public static Specification<Hotel> priceAtMost(Double maxPrice) {
        return (root, query, cb) ->
                maxPrice == null ? null : cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }
}
