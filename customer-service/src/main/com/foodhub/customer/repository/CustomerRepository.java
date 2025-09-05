package repository;
import main.java.com.example.foodhub360.foodhub360.Customer;
import main.java.com.example.foodhub360.foodhub360.MembershipLevel;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

    @Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {
    Optional<Customer> findByEmail(String email);
    boolean existsByEmail(String email);
    List<Customer> findByMembershipLevel(MembershipLevel level);   
}