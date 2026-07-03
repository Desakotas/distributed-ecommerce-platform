package org.example.distributed_ecommerce_platform.repository;

import org.example.distributed_ecommerce_platform.models.CartItem;
import org.example.distributed_ecommerce_platform.models.Product;
import org.example.distributed_ecommerce_platform.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    CartItem findByUserAndProduct(User user, Product product);

    void deleteByUserAndProduct(User user, Product product);

    List<CartItem> findByUser(User user);

    void deleteByUser(User user);

}
