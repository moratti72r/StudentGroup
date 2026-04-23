package org.studentgroup.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.studentgroup.dto.GroupDto;
import org.studentgroup.model.Group;
import org.studentgroup.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class GroupController {

    @Autowired
    private GroupService groupService;

    @GetMapping("/groups")
    public String listGroups(Model model,
                             @RequestParam(name = "pageNum", defaultValue = "0") int pageNum) {

        Pageable pageable = PageRequest.of(pageNum, 10, Sort.by("createdAt").descending());
        Page<GroupDto> groupDtoPage = groupService.getAllGroups(pageable);
        model.addAttribute("groups", groupDtoPage.getContent());
        model.addAttribute("currentPage", pageNum);
        model.addAttribute("totalPages", groupDtoPage.getTotalPages());
        model.addAttribute("hasNext", groupDtoPage.hasNext());
        model.addAttribute("hasPrev", groupDtoPage.hasPrevious());
        return "groups";
    }

    @PostMapping("/groups")
    public String addGroup(@RequestParam String name) {
        Group group = new Group();
        group.setName(name);
        groupService.saveGroup(group);
        return "redirect:/students?groupId=" + group.getId();
    }
}
