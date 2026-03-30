package com.hm.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDTO {
    //결과에서 뭐 쓸지? or db(테이블)보고 따라써라
        private int no;
        private String name;
        private int age;

}
