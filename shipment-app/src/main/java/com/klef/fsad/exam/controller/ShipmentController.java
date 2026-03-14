package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing Shipment management endpoints.
 *
 *  POST  /api/shipments          → Add a new shipment
 *  PUT   /api/shipments/{id}     → Update an existing shipment
 *  GET   /api/shipments          → Get all shipments
 *  GET   /api/shipments/{id}     → Get shipment by ID
 */
@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    // ─── POST: Add Shipment ──────────────────────────────────────────────────────

    /**
     * Add a new shipment.
     * The request body MUST include a non-null shipmentId.
     *
     * URL  : POST http://localhost:8080/api/shipments
     * Body : JSON with shipmentId, name, shipmentDate, status, etc.
     */
    @PostMapping
    public ResponseEntity<?> addShipment(@RequestBody Shipment shipment) {
        try {
            Shipment saved = shipmentService.addShipment(shipment);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // ─── PUT: Update Shipment ────────────────────────────────────────────────────

    /**
     * Update an existing shipment by its ID.
     * Only the fields present in the request body will be updated.
     *
     * URL  : PUT http://localhost:8080/api/shipments/{shipmentId}
     * Body : JSON with the fields to update
     */
    @PutMapping("/{shipmentId}")
    public ResponseEntity<?> updateShipment(
            @PathVariable String shipmentId,
            @RequestBody Shipment updatedShipment) {
        try {
            Shipment updated = shipmentService.updateShipment(shipmentId, updatedShipment);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // ─── GET: All Shipments ──────────────────────────────────────────────────────

    /**
     * Retrieve all shipments.
     *
     * URL : GET http://localhost:8080/api/shipments
     */
    @GetMapping
    public ResponseEntity<List<Shipment>> getAllShipments() {
        return ResponseEntity.ok(shipmentService.getAllShipments());
    }

    // ─── GET: Shipment by ID ─────────────────────────────────────────────────────

    /**
     * Retrieve a specific shipment by ID.
     *
     * URL : GET http://localhost:8080/api/shipments/{shipmentId}
     */
    @GetMapping("/{shipmentId}")
    public ResponseEntity<?> getShipmentById(@PathVariable String shipmentId) {
        try {
            return ResponseEntity.ok(shipmentService.getShipmentById(shipmentId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
