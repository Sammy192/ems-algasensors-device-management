package com.algaworks.algasensors.device.management.domain.repositories;

import com.algaworks.algasensors.device.management.domain.models.Sensor;
import com.algaworks.algasensors.device.management.domain.models.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorRepository extends JpaRepository<Sensor, SensorId> {
}
