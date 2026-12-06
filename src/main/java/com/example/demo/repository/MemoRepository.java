package com.example.demo.repository;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.entity.Memo;

@Mapper
public interface MemoRepository {

    // メモを登録する
    void insert(@Param("memo") Memo memo);

    // メモを削除する
    void delete(@Param("memoId") Integer memoId);
}
