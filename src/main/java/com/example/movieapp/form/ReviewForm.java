package com.example.movieapp.form;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ReviewForm {

    @NotBlank(message = "请输入昵称")
    @Size(max = 40, message = "昵称不要超过40个字符")
    private String nickname;

    @Min(value = 1, message = "评分最低 1 分")
    @Max(value = 10, message = "评分最高 10 分")
    private Integer rating;

    @NotBlank(message = "请输入评论内容")
    @Size(max = 1000, message = "评论不要超过1000个字符")
    private String content;

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
