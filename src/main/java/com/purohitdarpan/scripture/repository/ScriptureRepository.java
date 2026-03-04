package com.purohitdarpan.scripture.repository;

import com.purohitdarpan.scripture.entity.Scripture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScriptureRepository  extends JpaRepository<Scripture,Long> {
}
