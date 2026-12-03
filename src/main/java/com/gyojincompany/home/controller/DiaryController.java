package com.gyojincompany.home.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gyojincompany.home.entity.Diary;
import com.gyojincompany.home.service.DiaryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/diary")
@RequiredArgsConstructor
public class DiaryController {
	
	private final DiaryService diaryService;
	
	//새 일기 쓰기 요청
	@PostMapping
	public Diary diaryCreate(@RequestBody Diary diary) {
		return diaryService.writeDiary(diary);
	}
	
	//모든 일기 가져오기 요청
	@GetMapping
	public List<Diary> diaryList() {
		return diaryService.getDiaryList();
	}
	
	//특정 id의 일기 가져오기 요청
	@GetMapping("/{id}")
	public Diary getDiarybyId(@PathVariable("id") Long id) {
		return diaryService.getDiary(id);
	}
		
	//특정 id의 일기 수정하기 요청
	@PutMapping("/{id}")
	public Diary updateDiary(@PathVariable("id") Long id, @RequestBody Diary updateDiary) {
		//현재 updateDiary에는 id는 없고, 나머지 content, emotionId, date 채워진 상태
		updateDiary.setId(id); //id만 채워주고 다시 db에 저장
		return diaryService.writeDiary(updateDiary);
	}
	
	//특정 id의 일기 삭제하기 요청
	@DeleteMapping("/{id}")
	public void deleteDiaryById(@PathVariable("id") Long id) {
		diaryService.deleteDiary(id);
	}
	
	
}
