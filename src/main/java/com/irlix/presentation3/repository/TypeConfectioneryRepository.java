package com.irlix.presentation3.repository;

import com.irlix.presentation3.mappers.TypeConfectionery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Интерфейс TypeConfectioneryRepository
 */
@Repository
public interface TypeConfectioneryRepository extends JpaRepository<TypeConfectionery, Long> {
}
