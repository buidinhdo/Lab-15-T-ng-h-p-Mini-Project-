package com.example.lab15_tnghpminiproject.model;

public class News {

    public int id;
    public String title;
    public String body;
    public String imageUrl;

    public News(int id) {
        this.id = id;
        this.title = "Tin tức công nghệ số " + id;
        this.body = "Đây là bản tin công nghệ số " + id +
                " phản ánh tình hình chuyển đổi số, AI và công nghệ tại Việt Nam.";
        this.imageUrl = "https://picsum.photos/300/200?random=" + id;
    }

    // Constructor rỗng (phòng khi dùng Retrofit sau này)
    public News() {
    }
}
