package com.purohitdarpan.puja.repository;

import com.purohitdarpan.puja.entity.Puja;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PujaRepository extends JpaRepository<Puja,Long> {
}
