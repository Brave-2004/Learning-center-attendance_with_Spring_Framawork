package G50.service;

import G50.dto.GroupDTO;

import java.util.List;

public interface GroupService {
    List<GroupDTO> read();
    GroupDTO read(Integer id);
    GroupDTO create(GroupDTO groupDTO);
    GroupDTO update(GroupDTO groupDTO, Integer id);
    void delete(Integer id);
}
