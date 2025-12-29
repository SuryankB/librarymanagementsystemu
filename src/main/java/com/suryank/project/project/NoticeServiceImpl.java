package com.suryank.project.project;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository repository;

    public NoticeServiceImpl(NoticeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Notice> getAll() {
        return repository.findAll();
    }

    @Override
    public Notice save(Notice notice) {
        return repository.save(notice);
    }

    @Override
    public Notice getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Notice update(Long id, Notice notice) {
        Notice existing = getById(id);
        if (existing != null) {
            existing.setTitle(notice.getTitle());
            existing.setDescription(notice.getDescription());
            return repository.save(existing);
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
