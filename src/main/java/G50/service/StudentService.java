package G50.service;

import G50.dto.StudentDto;

import java.util.List;

public interface StudentService {
    List<StudentDto> read();
    StudentDto read(Integer id);
    StudentDto create(StudentDto studentDto);
    StudentDto update(StudentDto studentDto, Integer id);
    void delete(Integer id);

}
