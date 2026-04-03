package com.tuempresa.pagos.repository;

import com.tuempresa.pagos.model.transaccion.Reembolso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReembolsoRepository extends JpaRepository<Reembolso, Long> {
}
