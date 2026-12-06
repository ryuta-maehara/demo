package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Memo;
import com.example.demo.repository.MemoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemoServiceImpl implements MemoService {

    private final MemoRepository memoRepository;

    @Override
    @Transactional
    public void regist(Memo memo) {
        // メモ登録の処理を実装する
        memoRepository.insert(memo);
    }

    @Override
    @Transactional
    public void remove(Integer memoId) {
        // メモ削除の処理を実装する
        memoRepository.delete(memoId);
    }
}
