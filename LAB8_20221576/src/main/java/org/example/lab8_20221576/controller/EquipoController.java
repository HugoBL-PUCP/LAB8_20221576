package org.example.lab8_20221576.controller;

import org.example.lab8_20221576.entity.Equipo;
import org.example.lab8_20221576.repository.EquipoRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/equipo")
public class EquipoController {

    final  EquipoRepository equipoRepository;

    public EquipoController(EquipoRepository equipoRepository) { this.equipoRepository = equipoRepository; }

    // REGISTRAR
    @PostMapping(value = {"", "/"})
    public ResponseEntity<HashMap<String, Object>> guardarEquipo(
            @RequestBody Equipo equipo,
            @RequestParam(value = "fetchId", required = false) boolean fetchId) {

        HashMap<String, Object> responseJson = new HashMap<>();

        equipoRepository.save(equipo);
        if (fetchId) {
            responseJson.put("id", equipo.getId());
        }
        responseJson.put("estado", "Activo");
        return ResponseEntity.status(HttpStatus.CREATED).body(responseJson);
    }

    //LISTAR
    @GetMapping(value = {"/list", ""})
    public List<Equipo> listaEquipos() {
        return equipoRepository.findAll();
    }

    @GetMapping("/buscar/{equipoTag}")
    public HashMap<String, Object> buscar(@PathVariable("equipoTag") int equipoTag) {

        HashMap<String, Object> respuesta = new HashMap<>();

        Optional<Equipo> byId = equipoRepository.findById(equipoTag);
        if (byId.isPresent()) {
            respuesta.put("result", "ok");
            respuesta.put("producto", byId.get());
            return respuesta;
        } else {
            respuesta.put("result", "no existe");
            return respuesta;
        }
    }

    //OBTENER
    @GetMapping(value = "/{id}")
    public ResponseEntity<HashMap<String, Object>> buscarEquipo(@PathVariable("id") String idStr) {


        try {
            int id = Integer.parseInt(idStr);
            Optional<Equipo> byId = equipoRepository.findById(id);

            HashMap<String, Object> respuesta = new HashMap<>();

            if (byId.isPresent()) {
                respuesta.put("result", "ok");
                respuesta.put("equipo", byId.get());
            } else {
                respuesta.put("result", "no existe");
            }
            return ResponseEntity.ok(respuesta);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    // ACTUALIZAR
    @PutMapping(value = {"", "/"}, consumes = {MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public ResponseEntity<HashMap<String, Object>> actualizar(Equipo equipoRecibido) {

        HashMap<String, Object> rpta = new HashMap<>();

        if (equipoRecibido.getId() != null && equipoRecibido.getId() > 0) {

            Optional<Equipo> byId = equipoRepository.findById(equipoRecibido.getId());
            if (byId.isPresent()) {
                Equipo equipoFromDb = byId.get();

                if (equipoRecibido.getEquipoNombre() != null)
                    equipoFromDb.setEquipoNombre(equipoRecibido.getEquipoNombre());

                if (equipoRecibido.getEquipoTag() != null)
                    equipoFromDb.setEquipoTag(equipoRecibido.getEquipoTag());

                if (equipoRecibido.getCapitanNombre() != null)
                    equipoFromDb.setCapitanNombre(equipoRecibido.getCapitanNombre());

                if (equipoRecibido.getJugadoresCantidad() != null)
                    equipoFromDb.setJugadoresCantidad(equipoRecibido.getJugadoresCantidad());

                if (equipoRecibido.getJuego() != null)
                    equipoFromDb.setJuego(equipoRecibido.getJuego());

                if (equipoRecibido.getPais() != null)
                    equipoFromDb.setPais(equipoRecibido.getPais());

                if (equipoRecibido.getCorreo() != null)
                    equipoFromDb.setCorreo(equipoRecibido.getCorreo());

                if (equipoRecibido.getTelefono() != null)
                    equipoFromDb.setTelefono(equipoRecibido.getTelefono());

                equipoRepository.save(equipoFromDb);
                rpta.put("result", "ok");
                return ResponseEntity.ok(rpta);
            } else {
                rpta.put("result", "error");
                rpta.put("msg", "El ID del equipo enviado no existe");
                return ResponseEntity.badRequest().body(rpta);
            }
        } else {
            rpta.put("result", "error");
            rpta.put("msg", "debe enviar un equipo con ID");
            return ResponseEntity.badRequest().body(rpta);
        }
    }

    // BORRAR
    @DeleteMapping("")
    public ResponseEntity<HashMap<String, Object>> borrar(@RequestParam("id") String idStr){

        try{
            int id = Integer.parseInt(idStr);

            HashMap<String, Object> rpta = new HashMap<>();

            Optional<Equipo> byId = equipoRepository.findById(id);
            if(byId.isPresent()){
                equipoRepository.deleteById(id);
                rpta.put("result","ok");
            }else{
                rpta.put("result","no ok");
                rpta.put("msg","el ID enviado no existe");
            }

            return ResponseEntity.ok(rpta);
        }catch (NumberFormatException e){
            return ResponseEntity.badRequest().body(null);
        }
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HashMap<String, String>> gestionException(HttpServletRequest request) {
        HashMap<String, String> responseMap = new HashMap<>();
        if (request.getMethod().equals("POST") || request.getMethod().equals("PUT")) {
            responseMap.put("estado", "error");
            responseMap.put("msg", "Debe enviar un equipo");
        }
        return ResponseEntity.badRequest().body(responseMap);
    }

}
