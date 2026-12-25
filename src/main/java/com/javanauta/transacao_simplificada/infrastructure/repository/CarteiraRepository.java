package com.javanauta.transacao_simplificada.infrastructure.repository;

import com.javanauta.transacao_simplificada.infrastructure.entity.Carteira;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarteiraRepository extends JpaRepository<Carteira, Long> {
}
