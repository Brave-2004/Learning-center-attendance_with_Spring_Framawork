package G50.Controller;

import G50.dto.GroupDTO;
import G50.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/group")
@RequiredArgsConstructor
public class GroupController {
    public final GroupService groupService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping
    public List<GroupDTO> read() {
        return groupService.read();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public GroupDTO read(@PathVariable("id") Integer id) {
        return groupService.read(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public GroupDTO create(@RequestBody GroupDTO groupDTO) {
        return groupService.create(groupDTO);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public GroupDTO update(@RequestBody GroupDTO groupDTO, @PathVariable("id") Integer id) {
        return groupService.update(groupDTO, id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Integer id) {
        groupService.delete(id);
    }
}
