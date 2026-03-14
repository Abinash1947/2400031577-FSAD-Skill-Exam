package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import java.util.List;

/**
 * Service interface defining business operations for Shipment.
 */
public interface ShipmentService {

    /** Add a new shipment. Shipment ID must be provided and unique. */
    Shipment addShipment(Shipment shipment);

    /** Update an existing shipment identified by shipmentId. */
    Shipment updateShipment(String shipmentId, Shipment updatedShipment);

    /** Retrieve all shipments. */
    List<Shipment> getAllShipments();

    /** Retrieve a single shipment by its ID. */
    Shipment getShipmentById(String shipmentId);
}
