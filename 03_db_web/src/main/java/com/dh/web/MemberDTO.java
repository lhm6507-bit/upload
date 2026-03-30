package com.dh.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class MemberDTO {
    // 결과에서 뭐 쓸지? or tbl
    private int number;
    private String name;
    private int age;
}
