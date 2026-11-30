package com.springsecuritycourse.mysecurityapp.service;

import com.springsecuritycourse.mysecurityapp.entity.Notice;

import java.util.List;
import java.util.Optional;

public interface NoticeService {

    List<Notice> findAllActiveNotices();

    List<Notice> findAll();
    Optional<Notice> findById(long noticeId);
    Notice save(Notice notice);
    void deleteById(long noticeId);

}
