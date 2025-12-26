package com.mkp.SpringJPA02.repo;

import com.mkp.SpringJPA02.entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepo extends JpaRepository<Laptop, Integer> {
}
