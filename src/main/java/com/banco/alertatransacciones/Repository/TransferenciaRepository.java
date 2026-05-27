package com.banco.alertatransacciones.Repository;

import com.banco.alertatransacciones.Model.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface TransferenciaRepository extends JpaRepository<Transferencia, Long> {
}
