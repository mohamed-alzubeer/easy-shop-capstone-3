package org.yearup.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.yearup.models.Order;
//JpaRepository<Order, Integer> connects the Order entity to the database and automatically provides methods like save(), findById(), and findAll()
//@Repository : identifies this interface as a repository.
@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
}
