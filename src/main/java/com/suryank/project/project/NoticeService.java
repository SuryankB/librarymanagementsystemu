package com.suryank.project.project;

import java.util.List;

public interface NoticeService {

    List<Notice> getAll();
    Notice save(Notice notice);
    Notice getById(Long id);
    Notice update(Long id, Notice notice);
    void deleteById(Long id);
}
