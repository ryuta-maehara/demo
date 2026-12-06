package com.example.demo.service;

import com.example.demo.entity.Memo;

public interface MemoService {

    // メモ登録
    void regist(Memo memo);

    // メモ削除
    void remove(Integer memoId);
}
