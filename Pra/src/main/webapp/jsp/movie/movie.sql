create table movie_test(
    m_no number(3) primary key,
    m_title varchar2(20 char) not null,
    m_actor varchar2(30 char) not null,
    m_img varchar2(200 char) not null,
    m_story varchar2(500 char) not null
);

create sequence movie_test_seq;

insert into movie_test values (movie_test_seq.nextval,'매트릭스','키아누','a.jpg','가상세계이야기~~^^');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '인터스텔라', '매튜 맥커너히', 'interstellar.jpg', '희망을 찾아 우주로 떠나는 아버지의 여정');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '기생충', '송강호', 'parasite.png', '두 가족의 만남이 불러온 걷잡을 수 없는 사건');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '인셉션', '레오나르도 디카프리오', 'inception.jpg', '타인의 꿈에 들어가 생각을 심는 거대한 작전');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '아바타', '샘 워싱턴', 'avatar.webp', '판도라 행성의 운명을 건 인류와 나비족의 전쟁');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '다크 나이트', '크리스찬 베일', 'darknight.jpg', '고담시의 평화를 지키려는 배트맨과 조커의 대결');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '타이타닉', '레오나르도 디카프리오', 'titanic.jpg', '거대한 배 위에서 펼쳐지는 운명적인 사랑 이야기');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '범죄도시', '마동석', 'the_outlaws.jpg', '괴물형사 마석도의 시원하고 통쾌한 범죄 소탕 작전');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '라라랜드', '라이언 고슬링', 'lalaland.png', '꿈과 사랑을 쫓는 두 남녀의 마법 같은 시간');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '어벤져스', '로버트 다우니 주니어', 'avengers.jpg', '지구의 위기를 막기 위해 뭉친 최강 히어로들');
INSERT INTO movie_test VALUES (movie_test_seq.nextval, '올드보이', '최민식', 'oldboy.jpg', '15년간 갇혀있던 남자의 처절한 복수극');

select * from movie_test;