package G50.Controller;

import G50.dto.LessonDto;
import G50.service.LessonService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lesson")
@RequiredArgsConstructor
public class LessonController {
    private final LessonService lessonService;

    @PreAuthorize("hasAnyRole('TEACHER','ADMIN')")
    @GetMapping
    public List<LessonDto> read() {
        return lessonService.read();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public LessonDto read(@PathVariable("id") Integer id) {
        return lessonService.read(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public LessonDto create(@RequestBody LessonDto lessonDto) {
        return lessonService.create(lessonDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public LessonDto update(@RequestBody LessonDto lessonDto, @PathVariable("id") Integer id) {
        return lessonService.update(lessonDto, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        lessonService.delete(id);
    }
}
