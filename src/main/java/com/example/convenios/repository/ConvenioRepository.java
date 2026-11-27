
package com.example.convenios.repository;

import com.example.convenios.entity.Convenio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConvenioRepository
        extends JpaRepository<Convenio, Long> {
}
