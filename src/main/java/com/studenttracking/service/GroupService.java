package com.studenttracking.service;

import com.studenttracking.model.Group;
import com.studenttracking.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GroupService {

    @Autowired
    private GroupRepository groupRepository;

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public Group getGroupById(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Группа не найдена с id: " + id));
    }

    public Group createGroup(Group group) {
        // Проверка на существование группы с такими же параметрами
        groupRepository.findByEnrollmentYearAndGroupNumberAndSubgroupNumber(
                group.getEnrollmentYear(), 
                group.getGroupNumber(), 
                group.getSubgroupNumber()
        ).ifPresent(existingGroup -> {
            throw new RuntimeException("Группа с такими параметрами уже существует");
        });
        
        return groupRepository.save(group);
    }

    public Group updateGroup(Long id, Group groupDetails) {
        Group group = getGroupById(id);
        group.setEnrollmentYear(groupDetails.getEnrollmentYear());
        group.setGroupNumber(groupDetails.getGroupNumber());
        group.setSubgroupNumber(groupDetails.getSubgroupNumber());
        return groupRepository.save(group);
    }

    public void deleteGroup(Long id) {
        groupRepository.deleteById(id);
    }
}


