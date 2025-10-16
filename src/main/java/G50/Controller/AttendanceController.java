package G50.Controller;

import G50.dto.AttendanceDto;
import G50.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/attendance")
@RestController
@RequiredArgsConstructor
public class AttendanceController {
    public final AttendanceService attendanceService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping
    public List<AttendanceDto> read() {
        return attendanceService.read();
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/{id}")
    public AttendanceDto readById(@PathVariable("id") Integer id) {
        return attendanceService.readById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public AttendanceDto create(@RequestBody AttendanceDto attendanceDto) {
        return attendanceService.create(attendanceDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public AttendanceDto update(@RequestBody AttendanceDto attendanceDto, @PathVariable("id") Integer id) {
        return attendanceService.update(attendanceDto, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        attendanceService.delete(id);
    }
}
