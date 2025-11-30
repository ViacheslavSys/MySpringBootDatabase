package ru.syskov.myspringbootdatabase.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.syskov.myspringbootdatabase.entity.Discipline;
import ru.syskov.myspringbootdatabase.service.DisciplineService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DisciplineController {
    @Autowired
    private DisciplineService disciplineService;

    @GetMapping("/disciplines")
    public ResponseEntity<Map<String, Object>> allDisciplines() {
        try {
            List<Discipline> allDisciplines = disciplineService.getAllDisciplines();
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Disciplines have been successfully found",
                    "data", allDisciplines
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Disciplines not found: " + e.getMessage()
            ));
        }
    }


    @GetMapping("/disciplines/{id}")
    public ResponseEntity<Map<String, Object>> getDiscipline(@PathVariable("id") int id) {
        try {
            Discipline foundDiscipline = disciplineService.getDiscipline(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Discipline successfully found",
                    "data", foundDiscipline
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Discipline not found: " + e.getMessage()
            ));
        }
    }

    @PostMapping("/disciplines")
    public ResponseEntity<Map<String, Object>> saveStudent(@RequestBody Discipline discipline) {
        try {
            Discipline savedDiscipline = disciplineService.saveDiscipline(discipline);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "success", true,
                    "message", "Discipline created",
                    "data", savedDiscipline
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Failed to create discipline: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/disciplines")
    public ResponseEntity<Map<String, Object>> updateStudent(@RequestBody Discipline discipline) {
        try {
            Discipline updatedDiscipline = disciplineService.saveDiscipline(discipline);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Discipline successfully updated",
                    "data", updatedDiscipline
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                    "success", false,
                    "message", "Error updating discipline: " + e.getMessage()
            ));
        }
    }

    @DeleteMapping("/disciplines/{id}")
    public ResponseEntity<Map<String, Object>> deleteStudent(@PathVariable("id") int id) {
        try {
            disciplineService.deleteDiscipline(id);
            return ResponseEntity.status(HttpStatus.OK).body(Map.of(
                    "success", true,
                    "message", "Discipline successfully deleted"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "success", false,
                    "message", "Discipline with ID " + id + " not found"
            ));
        }
    }
}
