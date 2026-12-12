# 이 프로젝트는 ...
Spring 수업 내용을 기반으로 개인적인 복습을 위한 것입니다.

# 프로젝트 별 설명
## SpringBoot01
```
사원 생성
```
## SpringBoot02
``` 
카페 API 만들기
콘솔로 주문하기 (1,2,3,4, .. 메뉴 선택)
- 커피는 DB 에 정해진 개수만큼 존재
- 주문할때마다 감소
- 따로 품절 처리는 하지않음. -> 의도적으로 에러 내보기
커피 데이터
: Long id, String coffeeName, int count
기능
- 주문 order(coffeeName, count);
- 커피 채우기 (coffeeName);
```
## SpringBoot03
``` 
이동헌 강사님 예제 중 SpringBoot05 를 이용해서, Filter 를 추가 해 금칙어가 있는 게시판 만들기
```
## SpringBoot04
``` 

```
## SpringBoot05
``` 

```

---
# 문제 상황들 모아보기
## 문제) git commit 메시지 깨짐 문제
아래 코드를 git bash에 입력 하면 해결
```
git config --global i18n.commitEncoding utf-8
git config --global i18n.logOutputEncoding utf-8
git config --global core.quotepath false
```