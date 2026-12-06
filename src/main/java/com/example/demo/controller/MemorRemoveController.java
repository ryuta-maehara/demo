package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.Memo;
import com.example.demo.form.MemoRemoveForm;
import com.example.demo.service.MemoService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MemorRemoveController {

    private final MemoService memoService;

    /**
     * メモ削除リクエスト
     * 
     * @param form
     * @param bindingResult
     * @return "memo-regist"
     * @return "memo-confirm-regist"
     */
    @PostMapping("/memo-remove")
    public String remove(@ModelAttribute MemoRemoveForm form) {
        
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
    public String confirmRemove(@ModelAttribute MemoRemoveForm form,
            RedirectAttributes redirectAttributes) {

        // メモ削除処理を実行
        memoService.remove(form.getMemoId());

        // フラッシュスコープにメッセージを設定
        redirectAttributes.addFlashAttribute("message", "メモを削除しました。"); // 次のリクエストまで有効なメッセージを設定
        redirectAttributes.addFlashAttribute("taskId", form.getTaskId()); // 次のリクエストまで有効なメッセージを設定

        // 完了画面へ遷移
        return "redirect:/memo-complete";
    }

}
