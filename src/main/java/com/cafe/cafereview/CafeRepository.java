package com.cafe.cafereview;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CafeRepository extends JpaRepository<Cafe, Integer> {

    List<Cafe> findByCafeNameContainingIgnoreCaseOrLocationContainingIgnoreCase(String cafeName, String location);
boolean existsByCafeNameIgnoreCase(String cafeName);
}
