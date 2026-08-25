package com.fullstack.FullStack.domain;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource(path="vehicles")
public interface CarRepository extends CrudRepository<Car, Long> {

    //different search fields and types
    List<Car> findByBrandAndModel(String brand, String model);
    List<Car> findByBrand(String brand);

    //order-by ModelYear descending
    List<Car> findByModelOrderByModelYearDesc(String model);

    List<Car> findByModelYear(int modelYear);
    List<Car> findByColor(String color);
    List<Car> findByBrandOrColor(String brand, String color);

    @Query("select c from Car c where c.color like %?1")
    List<Car> findByColorEndingWith(String color);
}
