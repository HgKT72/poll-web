# Fruit Poll Web Project

## 1. 프로젝트 개요

이 프로젝트는 웹프로그래밍 과제용 **과일 선호도 조사 웹 애플리케이션**입니다.

사용자는 첫 화면에서 투표 화면 또는 결과 화면으로 이동할 수 있습니다.
투표 화면에서 좋아하는 과일을 선택하면 DB의 투표 수가 증가하고, 결과 화면에서 과일별 투표율을 확인할 수 있습니다.

주요 기능은 다음과 같습니다.

* 첫 화면에서 `VOTE`, `OUTCOME` 링크 제공
* 과일 선택 후 투표 가능
* 한 사용자가 여러 번 투표 가능
* 투표 결과를 득표율 높은 순서대로 출력
* 결과 화면에서 첫 화면으로 돌아가는 `Home` 링크 제공
* JSP, Servlet, JDBC, MySQL, CSS 사용
* MVC 패턴 적용

---

## 2. 개발 환경

프로젝트 실행에 사용한 환경은 다음과 같습니다.

| 항목                | 버전 / 내용                 |
| ----------------- | ----------------------- |
| IDE               | IntelliJ IDEA Ultimate  |
| JDK               | Microsoft OpenJDK 17    |
| Project SDK       | Java 17                 |
| Java source level | Java 8 기준               |
| WAS               | Apache Tomcat 9.0.118   |
| Servlet API       | `javax.servlet.*`       |
| Build Tool        | Maven                   |
| DB                | MySQL Server 8.0.46 x64 |
| DB 관리 도구          | MySQL Workbench 8.0 CE  |
| JDBC Driver       | MySQL Connector/J 8.4.0 |
| DB 이름             | `poll_db`               |
| Table 이름          | `fruit_poll`            |

주의할 점은 Tomcat 9를 사용하므로 Servlet import는 `jakarta.servlet.*`가 아니라 `javax.servlet.*`를 사용합니다.

```java
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
```

---

## 3. 프로젝트 구조

현재 프로젝트 구조는 다음과 같습니다.

```text
poll-web
├─ src
│  └─ main
│     ├─ java
│     │  └─ com
│     │     └─ example
│     │        └─ pollweb
│     │           ├─ controller
│     │           │  ├─ HomeController.java
│     │           │  ├─ OutComController.java
│     │           │  ├─ VoteController.java
│     │           │  └─ VotePageController.java
│     │           │
│     │           └─ model
│     │              ├─ DBUtil.java
│     │              ├─ Fruit.java
│     │              └─ FruitModel.java
│     │
│     └─ webapp
│        ├─ css
│        │  └─ style.css
│        ├─ WEB-INF
│        │  └─ web.xml
│        ├─ index.jsp
│        ├─ outcome.jsp
│        └─ vote.jsp
│
├─ pom.xml
└─ README.md
```

---

## 4. MVC 구조 설명

이 프로젝트는 Model, View, Controller로 나누어 구성했습니다.

### 4-1. Model

Model은 데이터와 DB 처리를 담당합니다.

| 파일                | 역할                               |
| ----------------- | -------------------------------- |
| `DBUtil.java`     | MySQL DB 연결 객체 생성                |
| `Fruit.java`      | 과일 데이터를 담는 객체                    |
| `FruitModel.java` | SQL 실행, 과일 목록 조회, 투표 수 증가, 결과 조회 |

### 4-2. View

View는 사용자에게 보여지는 화면을 담당합니다.

| 파일            | 역할                         |
| ------------- | -------------------------- |
| `index.jsp`   | 첫 화면, VOTE / OUTCOME 링크 표시 |
| `vote.jsp`    | 과일 선택 투표 화면                |
| `outcome.jsp` | 투표 결과 화면                   |
| `style.css`   | 화면 디자인                     |

### 4-3. Controller

Controller는 사용자의 요청을 받고 Model과 View를 연결합니다.

| 파일                        | URL          | 역할         |
| ------------------------- | ------------ | ---------- |
| `HomeController.java`     | `/home`      | 첫 화면으로 이동  |
| `VotePageController.java` | `/vote-page` | 투표 화면으로 이동 |
| `VoteController.java`     | `/vote`      | 투표 처리      |
| `OutComController.java`   | `/outcome`   | 결과 화면으로 이동 |

---

## 5. 실행 흐름

전체 실행 흐름은 다음과 같습니다.

```text
/home
  ↓
index.jsp
  ↓ VOTE 클릭
/vote-page
  ↓
vote.jsp
  ↓ 과일 선택 후 VOTE 버튼 클릭
/vote
  ↓
VoteController가 DB vote_count 증가
  ↓
/outcome?fruitId=선택한과일ID
  ↓
OutComController가 결과 조회
  ↓
outcome.jsp
  ↓ Home 클릭
/home
```

결과 화면만 바로 보고 싶으면 첫 화면에서 `OUTCOME`을 클릭하면 됩니다.

```text
/home
  ↓ OUTCOME 클릭
/outcome
  ↓
outcome.jsp
```

---

## 6. MySQL Server 설치 및 실행

### 6-1. MySQL Server 설치

MySQL Workbench만 설치되어 있으면 DB 서버가 실행되지 않을 수 있습니다.
반드시 **MySQL Server 8.0**이 설치되어 있어야 합니다.

MySQL Installer에서 다음 제품을 설치합니다.

```text
MySQL Server 8.0.46 - X64
MySQL Workbench 8.0 CE
```

설치 중 설정은 다음과 같이 진행했습니다.

```text
Config Type: Development Computer
TCP/IP: 체크
Port: 3306
Open Windows Firewall ports for network access: 체크
Authentication Method: Use Strong Password Encryption
Windows Service Name: MySQL80
Start the MySQL Server at System Startup: 체크
```

root 비밀번호는 과제 실습용으로 다음 값을 사용했습니다.

```text
root password: abc123
```

팀원 환경에서 비밀번호가 다르면 `DBUtil.java`의 `PASSWORD` 값을 본인 MySQL root 비밀번호로 수정해야 합니다.

---

## 7. MySQL Workbench에서 DB와 테이블 생성

MySQL Workbench를 실행한 뒤 `Local instance MySQL80`에 접속합니다.

접속 정보는 다음과 같습니다.

```text
Host: 127.0.0.1
Port: 3306
User: root
Password: abc123
```

접속 후 SQL Editor에서 아래 SQL을 실행합니다.

```sql
CREATE DATABASE poll_db
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;

USE poll_db;

CREATE TABLE fruit_poll (
    fruit_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    vote_count INT NOT NULL DEFAULT 0
);

INSERT INTO fruit_poll (name, vote_count) VALUES
('Banana', 1),
('Orange', 1),
('Apple', 1),
('Grape', 1);
```

초기값을 모두 1표씩 넣으면 전체 4표 중 각 과일이 1표씩 가지므로 초기 투표율은 모두 25%가 됩니다.

---

## 8. DB 확인용 SQL

DB와 테이블이 제대로 만들어졌는지 확인하려면 다음 SQL을 실행합니다.

```sql
USE poll_db;

SELECT * FROM fruit_poll;
```

정상적으로 생성되었다면 다음과 비슷하게 출력됩니다.

| fruit_id | name   | vote_count |
| -------: | ------ | ---------: |
|        1 | Banana |          1 |
|        2 | Orange |          1 |
|        3 | Apple  |          1 |
|        4 | Grape  |          1 |

투표율 확인용 SQL은 다음과 같습니다.

```sql
SELECT
    fruit_id,
    name,
    vote_count,
    ROUND(vote_count * 100.0 / (SELECT SUM(vote_count) FROM fruit_poll), 2) AS rate
FROM fruit_poll
ORDER BY rate DESC;
```

이 SQL은 전체 투표 수 대비 각 과일의 투표율을 계산하고, 투표율이 높은 순서대로 정렬합니다.

---

## 9. pom.xml 설정

Maven 프로젝트이므로 `pom.xml`에 MySQL JDBC Driver가 필요합니다.

`<dependencies>` 안에 다음 의존성을 추가합니다.

```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <version>8.4.0</version>
</dependency>
```

Tomcat 9에서 Servlet API를 사용하기 위해 다음 의존성이 들어가 있을 수 있습니다.

```xml
<dependency>
    <groupId>javax.servlet</groupId>
    <artifactId>javax.servlet-api</artifactId>
    <version>4.0.1</version>
    <scope>provided</scope>
</dependency>
```

수정 후 IntelliJ 오른쪽 Maven 창에서 새로고침하거나, 상단에 뜨는 `Load Maven Changes`를 누릅니다.

---

## 10. DBUtil.java 설명

`DBUtil.java`는 MySQL에 연결하기 위한 공통 클래스입니다.

현재 위치는 다음과 같습니다.

```text
src/main/java/com/example/pollweb/model/DBUtil.java
```

주요 코드는 다음과 같습니다.

```java
private static final String URL =
        "jdbc:mysql://localhost:3306/poll_db?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";

private static final String USER = "root";
private static final String PASSWORD = "abc123";
```

각 항목의 의미는 다음과 같습니다.

| 항목                          | 의미                     |
| --------------------------- | ---------------------- |
| `localhost`                 | 현재 내 컴퓨터의 MySQL 서버에 접속 |
| `3306`                      | MySQL 기본 포트            |
| `poll_db`                   | 사용할 데이터베이스 이름          |
| `serverTimezone=Asia/Seoul` | 시간대 설정                 |
| `characterEncoding=UTF-8`   | 한글 인코딩 설정              |
| `USER`                      | MySQL 사용자 이름           |
| `PASSWORD`                  | MySQL 비밀번호             |

JDBC Driver는 다음 코드로 로드합니다.

```java
Class.forName("com.mysql.cj.jdbc.Driver");
```

DB 연결이 필요할 때는 다음 메서드를 호출합니다.

```java
public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASSWORD);
}
```

즉, 다른 Model 클래스에서는 직접 URL, USER, PASSWORD를 반복해서 쓰지 않고 `DBUtil.getConnection()`을 호출해서 DB에 연결합니다.

---

## 11. Fruit.java 설명

`Fruit.java`는 과일 하나의 정보를 담는 Model 객체입니다.

필드는 다음과 같습니다.

```java
private int fruitId;
private String name;
private int voteCount;
private double rate;
```

각 필드의 의미는 다음과 같습니다.

| 필드          | 의미               |
| ----------- | ---------------- |
| `fruitId`   | 과일 고유 번호, DB의 PK |
| `name`      | 과일 이름            |
| `voteCount` | 득표 수             |
| `rate`      | 투표율              |

`FruitModel`에서 DB 조회 결과를 `Fruit` 객체에 담고, JSP에서는 이 객체를 이용해 화면에 출력합니다.

---

## 12. FruitModel.java 설명

`FruitModel.java`는 DB 작업을 담당합니다.

주요 메서드는 다음과 같습니다.

### 12-1. 투표 화면용 과일 목록 조회

```java
getFruitListForVote()
```

이 메서드는 투표 화면에 보여줄 과일 목록을 가져옵니다.

중요한 점은 투표 화면에서는 득표율 순서로 정렬하면 안 됩니다.
그래서 `fruit_id ASC` 기준으로 정렬합니다.

```sql
SELECT fruit_id, name, vote_count
FROM fruit_poll
ORDER BY fruit_id ASC;
```

이 메서드는 `VotePageController`에서 사용합니다.

### 12-2. 결과 화면용 과일 목록 조회

```java
getFruitResults()
```

이 메서드는 결과 화면에 보여줄 과일 목록을 가져옵니다.

결과 화면에서는 과제 요구사항에 따라 득표율이 높은 순서대로 정렬해야 하므로 다음 SQL을 사용합니다.

```sql
SELECT
    fruit_id,
    name,
    vote_count,
    ROUND(vote_count * 100.0 / (SELECT SUM(vote_count) FROM fruit_poll), 2) AS rate
FROM fruit_poll
ORDER BY rate DESC;
```

이 메서드는 `OutComController`에서 사용합니다.

### 12-3. 투표 수 증가

```java
addVote(int fruitId)
```

사용자가 선택한 과일의 `vote_count`를 1 증가시킵니다.

```sql
UPDATE fruit_poll
SET vote_count = vote_count + 1
WHERE fruit_id = ?;
```

`?`에는 사용자가 선택한 과일의 `fruitId`가 들어갑니다.

이 메서드는 `VoteController`에서 사용합니다.

### 12-4. 선택한 과일 조회

```java
getFruitById(int fruitId)
```

투표 직후 결과 화면에서 `You chose Banana.` 같은 문장을 출력하기 위해 선택한 과일 정보를 가져옵니다.

```sql
SELECT fruit_id, name, vote_count
FROM fruit_poll
WHERE fruit_id = ?;
```

이 메서드는 `OutComController`에서 사용합니다.

---

## 13. Controller 설명

### 13-1. HomeController.java

첫 화면으로 이동하는 Controller입니다.

URL 매핑은 다음과 같습니다.

```java
@WebServlet("/home")
```

사용자가 `/home`으로 접속하면 `index.jsp`로 forward합니다.

```java
request.getRequestDispatcher("/index.jsp").forward(request, response);
```

### 13-2. VotePageController.java

투표 화면으로 이동하는 Controller입니다.

URL 매핑은 다음과 같습니다.

```java
@WebServlet("/vote-page")
```

실행 흐름은 다음과 같습니다.

```text
/vote-page 요청
→ FruitModel에서 투표용 과일 목록 조회
→ request에 fruitList 저장
→ vote.jsp로 forward
```

투표 화면은 득표율 정렬이 아니라 기본 과일 순서로 출력해야 하므로 `getFruitListForVote()`를 사용합니다.

### 13-3. VoteController.java

실제 투표를 처리하는 Controller입니다.

URL 매핑은 다음과 같습니다.

```java
@WebServlet("/vote")
```

투표 form은 POST 방식으로 `/vote`에 요청을 보냅니다.

```jsp
<form action="<%= request.getContextPath() %>/vote" method="post">
```

실행 흐름은 다음과 같습니다.

```text
vote.jsp에서 과일 선택
→ POST /vote
→ request.getParameter("fruitId")로 선택한 과일 ID 받기
→ FruitModel.addVote(fruitId) 호출
→ /outcome?fruitId=선택한ID 로 redirect
```

투표 처리 후 결과 화면으로 이동하는 코드는 다음과 같습니다.

```java
response.sendRedirect(request.getContextPath() + "/outcome?fruitId=" + fruitId);
```

### 13-4. OutComController.java

결과 화면을 보여주는 Controller입니다.

URL 매핑은 다음과 같습니다.

```java
@WebServlet("/outcome")
```

실행 흐름은 다음과 같습니다.

```text
/outcome 요청
→ FruitModel에서 결과 목록 조회
→ request에 fruitList 저장
→ fruitId 파라미터가 있으면 선택한 과일도 조회
→ request에 selectedFruit 저장
→ outcome.jsp로 forward
```

---

## 14. JSP View 설명

### 14-1. index.jsp

첫 화면입니다.

기능은 다음과 같습니다.

* `VOTE` 링크 클릭 시 `/vote-page`로 이동
* `OUTCOME` 링크 클릭 시 `/outcome`으로 이동

예상 화면 구성은 다음과 같습니다.

```text
Survey for Your Favorite Fruit

Click vote to join the survey.
Click outcome for the result.

VOTE    OUTCOME
```

### 14-2. vote.jsp

투표 화면입니다.

`VotePageController`에서 넘겨준 `fruitList`를 이용해 radio button을 반복 출력합니다.

```jsp
ArrayList<Fruit> fruitList = (ArrayList<Fruit>) request.getAttribute("fruitList");
```

form의 action은 반드시 `/vote`여야 합니다.

```jsp
<form action="<%= request.getContextPath() %>/vote" method="post">
```

만약 action이 `/outcome`으로 되어 있으면 POST 요청이 결과 Controller로 가게 되고, `HTTP 메소드 POST는 이 URL에 의해 지원되지 않습니다` 오류가 발생할 수 있습니다.

### 14-3. outcome.jsp

결과 화면입니다.

`OutComController`에서 넘겨준 `fruitList`를 이용해 과일 이름, 투표율, 막대 그래프를 출력합니다.

```jsp
ArrayList<Fruit> fruitList = (ArrayList<Fruit>) request.getAttribute("fruitList");
Fruit selectedFruit = (Fruit) request.getAttribute("selectedFruit");
```

투표 직후라면 선택한 과일도 출력합니다.

```text
You chose Banana.
```

전체 참여자 수는 `fruitList`의 `voteCount`를 모두 더해서 계산합니다.

---

## 15. CSS 설명

`style.css`는 다음 위치에 있습니다.

```text
src/main/webapp/css/style.css
```

JSP에서는 다음 코드로 CSS를 불러옵니다.

```jsp
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
```

결과 화면의 과일 이름 배경색은 출력 순서에 따라 다르게 적용했습니다.

```css
.result-row:nth-child(1) .fruit-name {
    background-color: yellow;
}

.result-row:nth-child(2) .fruit-name {
    background-color: orange;
}

.result-row:nth-child(3) .fruit-name {
    background-color: pink;
}

.result-row:nth-child(4) .fruit-name {
    background-color: red;
}
```

주의할 점은 이 색상은 과일 고정 색상이 아니라 **결과 화면의 출력 순서 기준**입니다.
결과 화면은 득표율 내림차순으로 출력되므로 1등은 노랑, 2등은 주황, 3등은 분홍, 4등은 빨강으로 표시됩니다.

---

## 16. IntelliJ에서 Tomcat 실행 설정

IntelliJ에서 다음 순서로 확인합니다.

```text
Run
→ Edit Configurations
→ Tomcat Server
→ Local
```

설정값은 다음과 같이 맞춥니다.

```text
Application Server: Tomcat 9.0.118
HTTP Port: 8080
```

Deployment 탭에서 다음 Artifact가 등록되어 있어야 합니다.

```text
poll-web:war exploded
```

Application context는 IntelliJ 설정에 따라 다음처럼 나올 수 있습니다.

```text
/poll_web_war_exploded
```

또는 직접 다음처럼 바꿀 수 있습니다.

```text
/poll-web
```

현재 오류 메시지 기준으로는 context path가 다음과 같았습니다.

```text
/poll_web_war_exploded
```

따라서 실행 주소는 다음과 같습니다.

```text
http://localhost:8080/poll_web_war_exploded/home
```

만약 context path를 `/poll-web`으로 바꾸면 실행 주소는 다음과 같습니다.

```text
http://localhost:8080/poll-web/home
```

---

## 17. 실행 순서

팀원이 처음 실행할 때는 아래 순서대로 진행하면 됩니다.

### 1단계. MySQL Server 실행 확인

Windows에서 `서비스` 앱을 열고 다음 항목을 확인합니다.

```text
MySQL80
```

상태가 `실행 중`이어야 합니다.
중지 상태면 우클릭 후 `시작`을 누릅니다.

### 2단계. Workbench 접속

MySQL Workbench에서 `Local instance MySQL80`에 접속합니다.

```text
User: root
Password: abc123
Port: 3306
```

### 3단계. DB 생성 SQL 실행

README의 7번 SQL을 실행합니다.

### 4단계. IntelliJ에서 프로젝트 열기

`poll-web` 프로젝트를 IntelliJ로 엽니다.

### 5단계. Maven 의존성 로드

`pom.xml` 수정 후 Maven을 새로고침합니다.

```text
Load Maven Changes
```

### 6단계. Tomcat 실행

IntelliJ에서 Tomcat을 실행합니다.

### 7단계. 브라우저 접속

context path가 `/poll_web_war_exploded`인 경우:

```text
http://localhost:8080/poll_web_war_exploded/home
```

context path가 `/poll-web`인 경우:

```text
http://localhost:8080/poll-web/home
```

---

## 18. 자주 발생한 오류와 해결 방법

### 18-1. `mysql` 명령어가 PowerShell에서 인식되지 않는 경우

오류 예시:

```text
mysql : 'mysql' 용어가 cmdlet, 함수, 스크립트 파일 또는 실행할 수 있는 프로그램 이름으로 인식되지 않습니다.
```

원인은 보통 MySQL Server가 설치되지 않았거나 PATH에 등록되지 않은 것입니다.

Workbench 접속이 된다면 과제 진행에는 문제가 없습니다.
Workbench도 접속되지 않으면 MySQL Installer에서 MySQL Server 8.0을 설치해야 합니다.

### 18-2. Workbench에서 `Unable to connect to 127.0.0.1:3306`

원인은 MySQL 서버가 실행 중이 아니기 때문일 가능성이 높습니다.

해결 방법:

```text
Windows 서비스
→ MySQL80 찾기
→ 우클릭
→ 시작
```

### 18-3. POST는 이 URL에 의해 지원되지 않는다는 오류

오류 예시:

```text
HTTP 메소드인 POST는 이 URL에 의해 지원되지 않습니다.
```

원인은 form의 POST 요청이 `doPost()`가 없는 Controller로 갔기 때문입니다.

`vote.jsp`의 form action이 반드시 다음과 같아야 합니다.

```jsp
<form action="<%= request.getContextPath() %>/vote" method="post">
```

그리고 `VoteController`에는 반드시 `doPost()`가 있어야 합니다.

### 18-4. `/outcome` 404 오류

오류 예시:

```text
요청된 리소스 [/poll_web_war_exploded/outcome]은(는) 가용하지 않습니다.
```

원인은 `/outcome` URL에 매핑된 Servlet을 Tomcat이 찾지 못했기 때문입니다.

확인할 것:

```java
@WebServlet("/outcome")
public class OutComController extends HttpServlet {
    ...
}
```

또한 Tomcat 9에서는 import가 `javax.servlet.*`인지 확인해야 합니다.

수정 후에는 Tomcat을 재시작합니다.

### 18-5. Java text blocks 오류

오류 예시:

```text
java: text blocks are not supported in -source 8
(use -source 15 or higher to enable text blocks)
```

프로젝트가 Java 8 source level로 컴파일되고 있어서 `""" ... """` 문법을 사용할 수 없다는 뜻입니다.

따라서 SQL 문자열은 다음처럼 문자열 연결 방식으로 작성합니다.

```java
String sql =
        "SELECT " +
        "fruit_id, " +
        "name, " +
        "vote_count " +
        "FROM fruit_poll " +
        "ORDER BY fruit_id ASC";
```

---

## 19. 현재 프로젝트에서 중요한 URL 정리

| URL          | Controller           | View          | 설명               |
| ------------ | -------------------- | ------------- | ---------------- |
| `/home`      | `HomeController`     | `index.jsp`   | 첫 화면             |
| `/vote-page` | `VotePageController` | `vote.jsp`    | 투표 화면            |
| `/vote`      | `VoteController`     | 없음            | 투표 처리 후 redirect |
| `/outcome`   | `OutComController`   | `outcome.jsp` | 결과 화면            |

---

## 20. 핵심 정리

이 프로젝트에서 가장 중요한 구조는 다음입니다.

```text
View에서 사용자가 요청
→ Controller가 요청 받음
→ Controller가 Model 호출
→ Model이 JDBC로 MySQL 접근
→ 결과를 request에 저장
→ JSP View로 forward
```

투표 처리 흐름은 다음입니다.

```text
vote.jsp
→ POST /vote
→ VoteController
→ FruitModel.addVote(fruitId)
→ MySQL fruit_poll 업데이트
→ redirect /outcome
→ OutComController
→ outcome.jsp
```

결과 조회 흐름은 다음입니다.

```text
/outcome
→ OutComController
→ FruitModel.getFruitResults()
→ 투표율 계산 SQL 실행
→ outcome.jsp에서 막대 그래프로 출력
```

투표 화면과 결과 화면의 목록 조회는 분리되어 있습니다.

```text
투표 화면: getFruitListForVote()
→ fruit_id 순서

결과 화면: getFruitResults()
→ 투표율 내림차순
```

이렇게 분리한 이유는 결과 화면은 득표율 순서가 맞지만, 투표 화면까지 득표율 순서로 바뀌면 사용자가 보는 과일 목록 순서가 계속 변하기 때문입니다.
