package G50.service;

import G50.dto.AttendanceDto;

import java.util.List;

public interface AttendanceService {
    List<AttendanceDto> read();
    AttendanceDto readById(Integer id);
    AttendanceDto create(AttendanceDto attendanceDto);
    AttendanceDto update(AttendanceDto attendanceDto, Integer id);
    void delete(Integer id);
}
