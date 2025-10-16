package G50.Controller;

import G50.dto.UserDto;
import G50.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserController {
    public final UserService userService;
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping
    public List<UserDto> read() {
        return userService.read();

    }
    @PreAuthorize("hasAnyRole('TEACHER', 'ADMIN')")
    @GetMapping("/{id}")
    public UserDto read(@PathVariable("id") Integer id) {
        return userService.read(id);

    }
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public UserDto create(@RequestBody UserDto userDto) {
        return userService.create(userDto);

    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public UserDto update(@PathVariable("id") Integer id,
                          @RequestBody UserDto userDto) {
        return userService.update(id, userDto);

    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        userService.delete(id);
    }


}


