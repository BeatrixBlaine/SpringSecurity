package com.springsecuritycourse.mysecurityapp.service.impl;

import com.springsecuritycourse.mysecurityapp.entity.Notice;
import com.springsecuritycourse.mysecurityapp.exception.ActiveNoticesNotFoundException;
import com.springsecuritycourse.mysecurityapp.repository.NoticeRepository;
import com.springsecuritycourse.mysecurityapp.service.NoticeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoticeServiceImpl implements NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeServiceImpl(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    @Override
    public List<Notice> findAllActiveNotices() {

        List<Notice> activeNoticeList = noticeRepository.findAllActiveNotices();

        if(activeNoticeList.isEmpty()) {
            throw new ActiveNoticesNotFoundException("There are no available notices");
        }

        return activeNoticeList;
    }

    @Override
    public List<Notice> findAll() {
        return List.of();
    }

    @Override
    public Optional<Notice> findById(long noticeId) {
        return Optional.empty();
    }

    @Override
    public Notice save(Notice notice) {
        return null;
    }

    @Override
    public void deleteById(long noticeId) {

    }
}
