# 시행착오

# 첫 시도
1. StringTokenizer 함수 사용
2. 해당 함수는 문자열을 구분자(공백 등) 기준으로 잘라서 token 단위로 저장함
3. 저장해둔 토큰을 한 번 꺼내서 쓰면 그 토큰은 다시 못 씀 (사라짐)
4. StringTokenizer의 `hasMoreElements()` 함수를 사용해서 남은 토큰이 있는지 확인할 예정
5. stack을 활용하여 후위 계산법 만들 예정
6. 찾아보니 java는 stack을 사용하기보다는 Deque라는 함수를 사용하라고한다. 
7. cladue에 물어보니 LinkedList도 비슷한 역할이 가능하다하여 이걸로 사용하기도 했다.

## 객체 생성
1. 토큰 객체만들었다.
2. 토큰에 숫자와 연산자필드를 만들어 각각 분리 할려하였다.
3. 하지만 직접 넣어보니 하나의 객체에 숫자만 들어가있거나 연산자만 들어가있는 경우가 많아 수정하기로했다.
4. 혹시 나중에 숫자와 연산자를 구분해야 할수도 있겠다 싶어 enum으로 숫자인지 연산자인지 넣기로하였다.






# 참고 자료
1. cladue code
2. https://smhope.tistory.com/204
3. https://developer-talk.tistory.com/772