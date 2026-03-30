package com.hm.pra.movie;

import lombok.Data;

@Data
public class MovieDTO {
    // 결과 페이지에 뭐 쓸지? or db 테이블 보고 써라
    private int no;
    private String title;
    private String actor;
    private String img;
    private String story;
}
