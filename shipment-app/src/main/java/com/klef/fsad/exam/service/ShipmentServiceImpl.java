package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for Shipment business logic.
 */
@Service
public class ShipmentServiceImpl implements ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    // ─── Add Shipment (POST) ────────────────────────────────────────────────────

    @Override
    public Shipment addShipment(Shipment shipment) {
        if (shipment.getShipmentId() == null || shipment.getShipmentId().isBlank()) {
            throw new IllegalArgumentException("Shipment ID must be provided and cannot be null or empty.");
        }
        if (shipmentRepository.existsById(shipment.getShipmentId())) {
            throw new IllegalArgumentException(
                    "Shipment with ID '" + shipment.getShipmentId() + "' already exists.");
        }
        return shipmentRepository.save(shipment);
    }

    // ─── Update Shipment (PUT) ──────────────────────────────────────────────────

    @Override
    public Shipment updateShipment(String shipmentId, Shipment updatedShipment) {
        Shipment existing = shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Shipment with ID '" + shipmentId + "' not found."));

        // Update only non-null fields from the request body
        if (updatedShipment.getName() != null)
            existing.setName(updatedShipment.getName());

        if (updatedShipment.getShipmentDate() != null)
            existing.setShipmentDate(updatedShipment.getShipmentDate());

        if (updatedShipment.getStatus() != null)
            existing.setStatus(updatedShipment.getStatus());

        if (updatedShipment.getSenderName() != null)
            existing.setSenderName(updatedShipment.getSenderName());

        if (updatedShipment.getReceiverName() != null)
            existing.setReceiverName(updatedShipment.getReceiverName());

        if (updatedShipment.getOrigin() != null)
            existing.setOrigin(updatedShipment.getOrigin());

        if (updatedShipment.getDestination() != null)
            existing.setDestination(updatedShipment.getDestination());

        if (updatedShipment.getWeightKg() != null)
            existing.setWeightKg(updatedShipment.getWeightKg());

        if (updatedShipment.getCarrier() != null)
            existing.setCarrier(updatedShipment.getCarrier());

        return shipmentRepository.save(existing);
    }

    // ─── Get All ────────────────────────────────────────────────────────────────

    @Override
    public List<Shipment> getAllShipments() {
        return shipmentRepository.findAll();
    }

    // ─── Get By ID ──────────────────────────────────────────────────────────────

    @Override
    public Shipment getShipmentById(String shipmentId) {
        return shipmentRepository.findById(shipmentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Shipment with ID '" + shipmentId + "' not found."));
    }
}
