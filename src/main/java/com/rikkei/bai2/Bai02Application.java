package com.rikkei.bai2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai02Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai02Application.class, args);
    }

}

// Trong Spring Boot, chúng ta thường không cần khai báo version cho các thư viện thuộc hệ sinh thái Spring (và cả nhiều thư viện phổ biến khác) nhờ vào cơ chế BOM (Bill of Materials).
//Quản lý tập trung: Spring Boot cung cấp một file cấu hình cha (Parent POM hoặc Dependency Management plugin trong Gradle). File này đã định nghĩa sẵn một danh sách các thư viện với các phiên bản đã được kiểm thử để đảm bảo tương thích 100% với nhau.
//Tránh xung đột (Dependency Hell): Nếu bạn tự khai báo phiên bản lẻ tẻ, rất dễ xảy ra tình trạng thư viện A cần thư viện C bản 1.0, nhưng thư viện B lại cần thư viện C bản 2.0, gây ra lỗi khi chạy. BOM giải quyết vấn đề này bằng cách chọn ra một "bản chuẩn" cho tất cả.
//Dễ nâng cấp: Khi bạn nâng cấp phiên bản Spring Boot (ví dụ từ 3.1 lên 3.2), tất cả các thư viện liên quan sẽ tự động được nâng cấp lên phiên bản tương ứng mà bạn không cần sửa từng dòng code trong build.gradle.
