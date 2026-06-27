package cl.duoc.ms_habitaciones_bs.service;

import cl.duoc.ms_habitaciones_bs.client.HabitacionDbFeignClient;
import cl.duoc.ms_habitaciones_bs.model.dto.HabitacionDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Slf4j
public class HabitacionService {

    private final HabitacionDbFeignClient habitacionDbFeignClient;

    public HabitacionService(HabitacionDbFeignClient habitacionDbFeignClient) {
        this.habitacionDbFeignClient = habitacionDbFeignClient;
    }

    //Listar
    public List<HabitacionDTO> listarHabitaciones() {
        log.info("BS - solicitando lista de habitaciones al DB");
        return habitacionDbFeignClient.listarHabitaciones();
    }

    //Crear
    public HabitacionDTO crearHabitacion(HabitacionDTO habitacionDTO) {
        log.info("BS - enviando habitación al DB para creación: {}", habitacionDTO);
        return habitacionDbFeignClient.crearHabitacion(habitacionDTO);
    }

    // Obtener por ID
    public HabitacionDTO obtenerHabitacionPorId(Long id) {
        log.info("BS - solicitando habitación {} al DB", id);
        return habitacionDbFeignClient.obtenerHabitacionPorId(id);
    }

    //Actualizar
    public HabitacionDTO actualizarHabitacion(Long id, HabitacionDTO habitacionDTO) {
        log.info("BS - enviando actualización de habitación {} al DB", id);
        return habitacionDbFeignClient.actualizarHabitacion(id, habitacionDTO);
    }

    //Eliminar
    public void eliminarHabitacion(Long id) {
        log.info("BS - eliminando habitación {} en DB", id);
        habitacionDbFeignClient.eliminarHabitacion(id);
    }
}