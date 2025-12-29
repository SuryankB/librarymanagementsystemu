package com.suryank.project.project;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notices")
public class NoticeController {

    private final NoticeService service;

    public NoticeController(NoticeService service) {
        this.service = service;
    }

    // POST /notices
    @PostMapping
    public Notice create(@RequestBody Notice notice) {
        return service.save(notice);
    }

    // GET /notices
    @GetMapping
    public List<Notice> getAll() {
        return service.getAll();
    }

    // PUT /notices/{id}
    @PutMapping("/{id}")
    public Notice update(@PathVariable Long id,
                         @RequestBody Notice notice) {
        return service.update(id, notice);
    }

    // DELETE /notices/{id}
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}
