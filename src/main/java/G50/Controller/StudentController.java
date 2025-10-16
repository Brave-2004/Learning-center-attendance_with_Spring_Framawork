package G50.Controller;

import G50.dto.StudentDto;
import G50.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("api/student")
@RestController
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping
    public List<StudentDto> read() {
        return studentService.read();
    }

    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/{id}")
    public StudentDto read(@PathVariable("id") Integer id) {
        return studentService.read(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public StudentDto create(@RequestBody StudentDto studentDto) {
        return studentService.create(studentDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public StudentDto update(@RequestBody StudentDto studentDto,
                             @PathVariable("id") Integer id) {
        return studentService.update(studentDto, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        studentService.delete(id);
    }

}
