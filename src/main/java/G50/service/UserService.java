package G50.service;

import G50.dto.UserDto;

import java.util.List;

public interface UserService {
    List<UserDto> read();
    UserDto read(Integer id);
    UserDto create(UserDto userDto);
    UserDto update(Integer id,UserDto userDto);
    void delete(Integer id);
}
