package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.entity.TaskDetail;
import com.example.demo.form.TaskRemoveForm;
import com.example.demo.service.TaskService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TaskRemoveController {

    private final TaskService taskService;

    /**
     * タスク削除リクエスト
     * 
     * @param form
     * @param bindingResult
     * @return "memo-regist"
     * @return "memo-confirm-regist"
     */
    @PostMapping("/task-remove")
    public String remove(@ModelAttribute TaskRemoveForm form, Model model) {

        // 取得したタスク詳細をmodelにセットする。
        TaskDetail taskDetail = taskService.findDetailByTaskId(form.getTaskId());
        model.addAttribute("taskDetail", taskDetail);

        // 確認画面へ遷移
        return "task-confirm-remove";
    }

    /**
     * タスク削除確認リクエスト
     * 
     * @param form
     * @param bindingResult
     * @param redirectAttributes
     * @return "memo-regist"
     * @return "redirect:/memo-complete"
     */
    @PostMapping("/task-confirm-remove")
    public String confirmRemove(@ModelAttribute TaskRemoveForm form,
            RedirectAttributes redirectAttributes) {

        // タスク削除処理を実行
        taskService.remove(form.getTaskId());

        // フラッシュスコープにメッセージを設定
        redirectAttributes.addFlashAttribute("message", "タスクを削除しました。"); // 次のリクエストまで有効なメッセージを設定

        // 完了画面へ遷移
        return "redirect:/task-complete";
    }

}
