package org.example.appointments;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;

import javax.annotation.processing.Generated;

@Entity
@Table(name ="appointment_table")
public class AppointmentEntity {
    @Id
    @GeneratedValue
    private Long id;
}
