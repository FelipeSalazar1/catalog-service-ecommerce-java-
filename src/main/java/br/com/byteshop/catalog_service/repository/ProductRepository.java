package br.com.byteshop.catalog_service.repository;

import br.com.byteshop.catalog_service.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
