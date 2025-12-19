package org.example.controllers;

import org.example.entities.Line;
import org.example.services.LineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lines")
public class LineController {

    private final LineService lineService;

    public LineController(LineService lineService) {
        this.lineService = lineService;
    }

    @GetMapping
    public List<Line> getAllLines() {
        return lineService.getAllLines();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Line> getLineById(@PathVariable Long id) {
        return lineService.getLineById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Line createLine(@RequestBody Line line) {
        return lineService.createLine(line);
    }

    @PutMapping("/{id}")
    public Line updateLine(@PathVariable Long id, @RequestBody Line lineDetails) {
        return lineService.updateLine(id, lineDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteLine(@PathVariable Long id) {
        lineService.deleteLine(id);
    }
}
