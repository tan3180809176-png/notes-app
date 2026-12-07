package com.example.notes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NoteRequest(
        @NotBlank(message = "标题不能为空")
        @Size(max = 200, message = "标题最长 200 个字")
        String title,

        @NotBlank(message = "内容不能为空")
        String content
) {
}