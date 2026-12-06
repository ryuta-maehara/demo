package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Memo;
import com.example.demo.form.MemoRegistForm;
import com.example.demo.service.MemoService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemoRegistController {

    private final MemoService memoService;

    /**
     * メモ登録画面表示リクエスト
     * 
     * @param form
     * @return "memo-regist"
     */
    @PostMapping("/memo-show-regist")
    public String showRegist(@ModelAttribute MemoRegistForm form) {

        // 登録画面へ遷移
        return "memo-regist";
    }

    /**
     * メモ登録リクエスト
     * 
     * @param form
     * @param bindingResult
     * @return "memo-regist"
     * @return "memo-confirm-regist"
     */
    @PostMapping("/memo-regist")
    public String regist(@Validated @ModelAttribute MemoRegistForm form,
            BindingResult bindingResult) {

        // 入力チェックエラーがある場合は、登録画面に戻る
        if (bindingResult.hasErrors()) {

            return "memo-regist";
        }

        // 確認画面へ遷移
        return "memo-confirm-regist";
    }

    /**
     * メモ登録確認リクエスト
     * 
     * @param form
     * @param bindingResult
     * @param redirectAttributes
     * @return "memo-regist"
     * @return "redirect:/memo-complete"
     */
    @PostMapping("/memo-confirm-regist")
    public String confirmRegist(@Validated @ModelAttribute MemoRegistForm form,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        // 入力チェックエラーがある場合は、登録画面に戻る
        if (bindingResult.hasErrors()) {

            return "memo-regist";
        }

        // form -> entity変換
        Memo memo = new Memo();
        memo.setTaskId(form.getTaskId());
        memo.setMemo(form.getMemo());

        // メモ登録処理を呼び出す
        memoService.regist(memo);

        // フラッシュスコープにメッセージを設定
        redirectAttributes.addFlashAttribute("message", "メモを登録しました。"); // 次のリクエストまで有効なメッセージを設定
        redirectAttributes.addFlashAttribute("taskId", form.getTaskId()); // 次のリクエストまで有効なメッセージを設定

        // 完了画面へ遷移
        return "redirect:/memo-complete";
    }

}
