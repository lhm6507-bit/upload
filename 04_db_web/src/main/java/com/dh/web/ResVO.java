package com.dh.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ResVO {
    // 결과에서 뭐 쓸지? or tbl
    private int no;
    private String name;
    private String place;
    private String img;
}
