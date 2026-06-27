package cl.duoc.ms_habitaciones_bs.client;

import cl.duoc.ms_habitaciones_bs.model.dto.HabitacionDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ms-habitaciones-bd", url = "${ms-habitaciones-bd.url}")
public interface HabitacionDbFeignClient {

    @GetMapping("/api/v1/habitaciones")
    List<HabitacionDTO> listarHabitaciones();

    @PostMapping("/api/v1/habitaciones")
    HabitacionDTO crearHabitacion(@RequestBody HabitacionDTO habitacionDTO);

    //Obtener por ID
    @GetMapping("/api/v1/habitaciones/{id}")
    HabitacionDTO obtenerHabitacionPorId(@PathVariable("id") Long id);

    //Actualizar
    @PutMapping("/api/v1/habitaciones/{id}")
    HabitacionDTO actualizarHabitacion(@PathVariable("id") Long id, @RequestBody HabitacionDTO habitacionDTO);

    //Eliminar
    @DeleteMapping("/api/v1/habitaciones/{id}")
    void eliminarHabitacion(@PathVariable("id") Long id);
}