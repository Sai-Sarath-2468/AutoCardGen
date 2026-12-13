
package com.example.demo.repository;

import com.example.demo.entity.VirtualCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VirtualCardRepository
        extends JpaRepository<VirtualCard, Long> {

    boolean existsByApplicationId(Long applicationId);

    boolean existsByCardNumber(String cardNumber);
}
