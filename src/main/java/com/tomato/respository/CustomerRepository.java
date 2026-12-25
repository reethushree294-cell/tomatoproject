package com.tomato.respository;


import java.util.Optional;

public interface CustomerRepository<Customer>  extends JpaRepository<Customer, Long>{

;




         

    Optional<Customer> findByEmail(String email);
}



