package com.example.demo.rest;

import com.example.demo.entity.Sinhvien;
import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController //đánh dấu sinhvienController là 1 restController
@RequestMapping("/sinhvien")// định nghĩa url gôc cho tất cả các api trong controller này
public class SinhvienController {
    public List<Sinhvien> danhSach;
    //được gọi ngay sau khi bean được khởi tạo và dependency injection hoàn tất
    @PostConstruct
    public void createDanhSach()
    {
        danhSach=new ArrayList<Sinhvien>();
        danhSach.add(new Sinhvien(1,"Nguyễn Văn A",19,"CNTT"));
        danhSach.add(new Sinhvien(2,"Nguyễn Văn B",19,"CNTT"));

        danhSach.add(new Sinhvien(3,"Nguyễn Văn C",19,"CNTT"));
        danhSach.add(new Sinhvien(4,"Nguyễn Văn D",19,"CNTT"));
        danhSach.add(new Sinhvien(5,"Nguyễn Văn E",19,"CNTT"));

    }

    @GetMapping("/")
    public List<Sinhvien> getDanhSach()
    {
        return danhSach;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Sinhvien> getSinhvienById(@PathVariable int id)
    {
        for(Sinhvien sv:danhSach)
        {  if(sv.getId()==id)
            return ResponseEntity.ok(sv);
        }

        return ResponseEntity.notFound().build();
    }

}
