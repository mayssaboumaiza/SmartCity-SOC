package org.example.services;

// LineService.java
import org.example.entities.Line;
import org.example.repositories.LineRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LineService {
    private final LineRepository lineRepository;

    public LineService(LineRepository lineRepository) {
        this.lineRepository = lineRepository;
    }

    public List<Line> getAllLines() {
        return lineRepository.findAll();
    }

    public Optional<Line> getLineById(Long id) {
        return lineRepository.findById(id);
    }

    public Line createLine(Line line) {
        return lineRepository.save(line);
    }

    public void initLines() {
        if(getAllLines().isEmpty()) { // éviter doublons
            createLine(new Line(null, "Line 1", "Description Line 1", "ACTIVE"));
            createLine(new Line(null, "Line 2", "Description Line 2", "ACTIVE"));
            createLine(new Line(null, "Line 3", "Description Line 3", "INACTIVE"));
        }
    }

    public Line updateLine(Long id, Line lineDetails) {
        Line line = lineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Line not found"));
        line.setName(lineDetails.getName());
        // ajouter d'autres champs si nécessaire
        return lineRepository.save(line);
    }

    public void deleteLine(Long id) {
        lineRepository.deleteById(id);
    }
}
