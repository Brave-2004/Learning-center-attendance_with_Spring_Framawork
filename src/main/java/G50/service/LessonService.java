package G50.service;

import G50.dto.LessonDto;
import G50.entity.Lesson;

import java.util.List;

public interface LessonService {
    List<LessonDto> read();

    LessonDto read(Integer id);

    LessonDto create(LessonDto lessonDto);

    LessonDto update(LessonDto lessonDto, Integer id);

    void delete(Integer id);
}
