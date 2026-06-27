package cl.duoc.ms_habitaciones_bs.controller;

import cl.duoc.ms_habitaciones_bs.model.dto.HabitacionDTO;
import cl.duoc.ms_habitaciones_bs.service.HabitacionService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/habitaciones")
@Slf4j
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public ResponseEntity<List<HabitacionDTO>> listar() {
        log.info("BS - GET /api/v1/habitaciones");
        return ResponseEntity.ok(habitacionService.listarHabitaciones());
    }

    @PostMapping
    public ResponseEntity<HabitacionDTO> crear(@Valid @RequestBody HabitacionDTO habitacionDTO) {
        log.info("BS - POST /api/v1/habitaciones, datos: {}", habitacionDTO);
        HabitacionDTO creado = habitacionService.crearHabitacion(habitacionDTO);
        log.info("BS - respuesta: {}", creado);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    //Obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<HabitacionDTO> obtenerPorId(@PathVariable Long id) {
        log.info("BS - GET /api/v1/habitaciones/{}", id);
        return ResponseEntity.ok(habitacionService.obtenerHabitacionPorId(id));
    }

    //Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<HabitacionDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody HabitacionDTO habitacionDTO) {
        log.info("BS - PUT /api/v1/habitaciones/{}", id);
        habitacionDTO.setId(id);
        return ResponseEntity.ok(habitacionService.actualizarHabitacion(id, habitacionDTO));
    }

    //Eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("BS - DELETE /api/v1/habitaciones/{}", id);
        habitacionService.eliminarHabitacion(id);
        return ResponseEntity.noContent().build();
    }
}