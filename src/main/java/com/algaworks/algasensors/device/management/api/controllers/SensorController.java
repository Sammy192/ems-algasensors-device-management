package com.algaworks.algasensors.device.management.api.controllers;

import com.algaworks.algasensors.device.management.api.dto.SensorInputDTO;
import com.algaworks.algasensors.device.management.api.dto.SensorOutputDTO;
import com.algaworks.algasensors.device.management.common.IdGenerator;
import com.algaworks.algasensors.device.management.domain.models.Sensor;
import com.algaworks.algasensors.device.management.domain.models.SensorId;
import com.algaworks.algasensors.device.management.domain.repositories.SensorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sensors")
@RequiredArgsConstructor
public class SensorController {

    private final SensorRepository sensorRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorOutputDTO create(@RequestBody SensorInputDTO sensorInputDTO) {
        Sensor sensor = Sensor.builder()
                .id(new SensorId(IdGenerator.generateTSID()))
                .name(sensorInputDTO.getName())
                .ip(sensorInputDTO.getIp())
                .location(sensorInputDTO.getLocation())
                .protocol(sensorInputDTO.getProtocol())
                .model(sensorInputDTO.getModel())
                .enabled(false)
                .build();

        sensor = sensorRepository.saveAndFlush(sensor);

        return SensorOutputDTO.builder()
                .id(sensor.getId().getId())
                .name(sensor.getName())
                .ip(sensor.getIp())
                .location(sensor.getLocation())
                .protocol(sensor.getProtocol())
                .model(sensor.getModel())
                .enabled(sensor.getEnabled())
                .build();
    }

}
