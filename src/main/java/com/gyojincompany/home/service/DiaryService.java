package com.gyojincompany.home.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.gyojincompany.home.entity.Diary;
import com.gyojincompany.home.repository.DiaryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DiaryService {
	
	private final DiaryRepository diaryRepository;
	
	//새로운 일기 쓰기
	public Diary writeDiary(Diary diary) {
		return diaryRepository.save(diary);
	}
	
	//모든 일기 가져오기
	public List<Diary> getDiaryList() {
		return diaryRepository.findAll();
	}
	
	//특정 id의 일기 가져오기
	public Diary getDiary(Long id) {
		return diaryRepository.findById(id).orElse(null);
	}
	
	//특정 id의 일기 수정하기
	//update->해당 id로 일기를 가져온 후 수정하고 다시 save(diary)
	
	//특정 id의 일기 삭제하기
	public void deleteDiary(Long id) {
		diaryRepository.deleteById(id);
	}
	

}
