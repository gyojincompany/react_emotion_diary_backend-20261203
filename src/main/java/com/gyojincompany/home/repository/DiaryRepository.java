package com.gyojincompany.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.home.entity.Diary;

public interface DiaryRepository extends JpaRepository<Diary, Long>{

}
