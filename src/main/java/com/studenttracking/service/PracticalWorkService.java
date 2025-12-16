package com.studenttracking.service;

import com.studenttracking.model.PracticalWork;
import com.studenttracking.repository.PracticalWorkRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PracticalWorkService {

    @Autowired
    private PracticalWorkRepository practicalWorkRepository;

    public List<PracticalWork> getAllPracticalWorks() {
        return practicalWorkRepository.findAll();
    }

    public PracticalWork getPracticalWorkById(Long id) {
        return practicalWorkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Практическая работа не найдена с id: " + id));
    }

    public PracticalWork createPracticalWork(PracticalWork practicalWork) {
        return practicalWorkRepository.save(practicalWork);
    }

    public PracticalWork updatePracticalWork(Long id, PracticalWork practicalWorkDetails) {
        PracticalWork practicalWork = getPracticalWorkById(id);
        practicalWork.setTitle(practicalWorkDetails.getTitle());
        practicalWork.setDescription(practicalWorkDetails.getDescription());
        return practicalWorkRepository.save(practicalWork);
    }

    public void deletePracticalWork(Long id) {
        practicalWorkRepository.deleteById(id);
    }
}


