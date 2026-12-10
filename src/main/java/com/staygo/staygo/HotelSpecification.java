
package com.staygo.staygo;

import org.springframework.data.jpa.domain.Specification;

public class HotelSpecification {

    public static Specification<Hotel> hasLocation(String location) {

        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("location"), location);
    }
}
