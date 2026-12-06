package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Memo;
import com.example.demo.form.MemoRegistForm;
import com.example.demo.form.MemoRemoveForm;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemorRemoveController {

    /**
     * メモ削除リクエスト
     * 
     * @param form
     * @param bindingResult
     * @return "memo-regist"
     * @return "memo-confirm-regist"
     */
    @PostMapping("/memo-remove")
    public String regist(@ModelAttribute MemoRemoveForm form) {
        
        // 確認画面へ遷移
        return "memo-confirm-remove";
    }

    /**
     * メモ削除確認リクエスト
     * 
     * @param form
     * @param bindingResult
     * @param redirectAttributes
     * @return "memo-regist"
     * @return "redirect:/memo-complete"
     */
    @PostMapping("/memo-confirm-remove")
    public String confirmRegist(@ModelAttribute MemoRemoveForm form,
            RedirectAttributes redirectAttributes) {

        // form -> entity変換
        Memo memo = new Memo();
        memo.setTaskId(form.getTaskId());
        memo.setMemo(form.getMemo());

        // dummy
        System.out.println("---- メモを削除します。");
        System.out.println(memo);

        // フラッシュスコープにメッセージを設定
        redirectAttributes.addFlashAttribute("message", "メモを削除しました。"); // 次のリクエストまで有効なメッセージを設定
        redirectAttributes.addFlashAttribute("taskId", form.getTaskId()); // 次のリクエストまで有効なメッセージを設定

        // 完了画面へ遷移
        return "redirect:/memo-complete";
    }

}
