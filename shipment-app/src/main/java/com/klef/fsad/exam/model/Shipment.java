package com.klef.fsad.exam.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "shipments")
public class Shipment {

    @Id
    @Column(name = "shipment_id", nullable = false)
    private String shipmentId;          // Manually provided, must not be null

    @Column(name = "name", nullable = false)
    private String name;                // Shipment name / description

    @Column(name = "shipment_date")
    private LocalDate shipmentDate;     // Date of shipment

    @Column(name = "status")
    private String status;              // e.g. PENDING, IN_TRANSIT, DELIVERED, CANCELLED

    @Column(name = "sender_name")
    private String senderName;

    @Column(name = "receiver_name")
    private String receiverName;

    @Column(name = "origin")
    private String origin;              // Source location

    @Column(name = "destination")
    private String destination;         // Destination location

    @Column(name = "weight_kg")
    private Double weightKg;            // Weight in kilograms

    @Column(name = "carrier")
    private String carrier;             // Courier / carrier name

    // ─── Constructors ───────────────────────────────────────────────────────────

    public Shipment() {}

    public Shipment(String shipmentId, String name, LocalDate shipmentDate, String status,
                    String senderName, String receiverName, String origin,
                    String destination, Double weightKg, String carrier) {
        this.shipmentId   = shipmentId;
        this.name         = name;
        this.shipmentDate = shipmentDate;
        this.status       = status;
        this.senderName   = senderName;
        this.receiverName = receiverName;
        this.origin       = origin;
        this.destination  = destination;
        this.weightKg     = weightKg;
        this.carrier      = carrier;
    }

    // ─── Getters & Setters ──────────────────────────────────────────────────────

    public String getShipmentId()                     { return shipmentId; }
    public void   setShipmentId(String shipmentId)    { this.shipmentId = shipmentId; }

    public String getName()                           { return name; }
    public void   setName(String name)                { this.name = name; }

    public LocalDate getShipmentDate()                { return shipmentDate; }
    public void      setShipmentDate(LocalDate d)     { this.shipmentDate = d; }

    public String getStatus()                         { return status; }
    public void   setStatus(String status)            { this.status = status; }

    public String getSenderName()                     { return senderName; }
    public void   setSenderName(String senderName)    { this.senderName = senderName; }

    public String getReceiverName()                   { return receiverName; }
    public void   setReceiverName(String receiverName){ this.receiverName = receiverName; }

    public String getOrigin()                         { return origin; }
    public void   setOrigin(String origin)            { this.origin = origin; }

    public String getDestination()                    { return destination; }
    public void   setDestination(String destination)  { this.destination = destination; }

    public Double getWeightKg()                       { return weightKg; }
    public void   setWeightKg(Double weightKg)        { this.weightKg = weightKg; }

    public String getCarrier()                        { return carrier; }
    public void   setCarrier(String carrier)          { this.carrier = carrier; }

    @Override
    public String toString() {
        return "Shipment{" +
               "shipmentId='" + shipmentId + '\'' +
               ", name='" + name + '\'' +
               ", shipmentDate=" + shipmentDate +
               ", status='" + status + '\'' +
               ", senderName='" + senderName + '\'' +
               ", receiverName='" + receiverName + '\'' +
               ", origin='" + origin + '\'' +
               ", destination='" + destination + '\'' +
               ", weightKg=" + weightKg +
               ", carrier='" + carrier + '\'' +
               '}';
    }
}
