package com.example.demo.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.entity.Memo;

@Mapper
public interface MemoRepository {

    // メモを登録する
    void insert(@Param("memo") Memo memo);

    // 1件メモを削除する
    void delete(@Param("memoId") Integer memoId);

    // タスクIDに紐づくメモをすべて削除する
    void deleteByTaskId(@Param("taskId") Integer taskId);
}
