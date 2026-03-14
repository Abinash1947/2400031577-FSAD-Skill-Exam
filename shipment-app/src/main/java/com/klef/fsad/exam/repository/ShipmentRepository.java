package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.model.Shipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Shipment entity.
 * Extends JpaRepository to provide built-in CRUD operations.
 * Primary key type is String (shipmentId).
 */
@Repository
public interface ShipmentRepository extends JpaRepository<Shipment, String> {
    // JpaRepository already provides:
    //   save(), findById(), findAll(), deleteById(), existsById(), etc.
}
