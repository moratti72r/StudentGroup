package org.studentgroup.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.studentgroup.dto.GroupDto;
import org.studentgroup.model.Group;
import org.studentgroup.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.studentgroup.repository.StudentRepository;

import java.util.List;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private StudentRepository studentRepository;

    public Page<GroupDto> getAllGroups(Pageable pageable) {

        Page<Group> groups = groupRepository.findAll(pageable);


        List<GroupDto> groupsDTOs = groups.stream().map(group -> new GroupDto(
                group.getId(),
                group.getName(),
                group.getId() != null ? studentRepository.countByGroup_Id(group.getId()) : null)
        ).toList();

        return new PageImpl<>(groupsDTOs, pageable, groups.getTotalElements());
    }

    public void saveGroup(Group group) {
        groupRepository.save(group);
    }

    public Group getGroupById(Long id) {
        return groupRepository.findById(id).orElseThrow(() -> new RuntimeException("Группа не найдена"));
    }

}
