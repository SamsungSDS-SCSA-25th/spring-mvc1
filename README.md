# spring-servlet

- ### 현대 웹 시스템의 구조
![web-system.png](img/web-system.png)

- ### 서블릿이란?
  - **"개발자가 비즈니스 로직 개발에만 집중"** 할 수 있도록, http의 모든 과정을 자동으로 처리해주는 패키지
  ![why-servlet.png](img/why-servlet.png)
  ![servlet-arch.png](img/servlet-arch.png)

  - request, reponse 인스턴스는 매번 생성
  - helloServlet 인스턴스는 **"싱글톤"** 재사용
    - 공유변수 사용에 유의!!!
  - **멀티쓰레드** 지원 -> 여러 클라이언트가 와도 ok
  ![multi-thread.png](img/multi-thread.png)
  - 하지만, 쓰레드 생성비용이 크고 서버 강제종료 위험성- -> **쓰레드 풀** 을 이용
  - 쓰레드 풀 이상의 리소스를 사용하지 않는다.
  - 쓰레드가 미리 생성되어 있어, 생성비용이 없다.
  ![thread-pool.png](img/thread-pool.png)

- ### HTML, HTTP API, CSR, SSR
  - 서버가 클라이언트에 반환하는 형식
    - 정적 리소스 (일반 html, img)
    ![static.png](img/static.png)
    - 동적 리소스 (타임리프, jsp)
    ![dynamic.png](img/dynamic.png)
    - **HTTP API (json)**
    ![api1.png](img/api1.png)
    ![api2.png](img/api2.png)

  - CSR vs SSR
  ![ssr-csr.png](img/ssr-csr.png)

- ### HttpServlet
  - #### HttpServletRequest
  - http request의 정보 조회 메서드들은 아래 코드 참고
    - [RequestHeaderServlet.java](src/main/java/com/example/spring_servlet/basic/request/RequestHeaderServlet.java)
  - 클라이언트가 서버로 http 요청하는 3가지 방법
  ![http-request.png](img/http-request.png)
    - GET 쿼리 파라미터 
      - [RequestParamServlet.java](src/main/java/com/example/spring_servlet/basic/request/RequestParamServlet.java)
    - POST HTML Form 
      - [RequestParamServlet.java](src/main/java/com/example/spring_servlet/basic/request/RequestParamServlet.java)
    - JSON 형식으로 http 요청 
      - [RequestBodyJsonServlet.java](src/main/java/com/example/spring_servlet/basic/request/RequestBodyJsonServlet.java)
  
  - #### HttpServletResponse
    - http response 만드는 메서드들은 아래 코드 참고
      - [ResponseHeaderServlet.java](src/main/java/com/example/spring_servlet/basic/response/ResponseHeaderServlet.java)
    - JSON 형태로 http 응답
      - [ResponseJsonServlet.java](src/main/java/com/example/spring_servlet/basic/response/ResponseJsonServlet.java)
    
- ### JSP의 등장
  - 단순히 Servlet 만으로 자바 코드로 html을 억지로 만드는 것은 비효율적
  - html 코드에 자바코드를 심는 **JSP** 를 배워보자!
    - 따라서, 동적 html의 코드가 좀 더 깔끔해짐
      - <% ~~ %> 안에 java 코드 넣을 수 있어, html 안에 로직 넣기 가능함
    - 하지만, JSP에 비즈니스 로직이 들어가 무거워진다는 단점이 있음 (유지보수 어려움)
    - **MVC 패턴** 의 등장!
      - 비즈니스 로직은 Servlet에서 처리
      - JSP는 View 역할에만 집중하게 하자

- ### MVC 패턴
  ![mvc.png](img/mvc.png)
  - #### Controller
    -  HTTP 요청을 받아서 파라미터를 검증하고, 비즈니스 로직을 실행한다. 그리고 뷰에 전달할 결과 데이터를
       조회해서 모델에 담는다.
    - (참고)
      - 컨트롤러에 비즈니스 로직을 둘 수도 있지만, 이렇게 되면 컨트롤러가 너무 많은 역할을 담당한다. 그래서 일반적
        으로 비즈니스 로직은 서비스(Service)라는 계층을 별도로 만들어서 처리한다. 그리고 컨트롤러는 비즈니스 로직
        이 있는 서비스를 호출하는 역할을 담당한다. 참고로 비즈니스 로직을 변경하면 비즈니스 로직을 호출하는 컨트롤
        러의 코드도 변경될 수 있다. 앞에서는 이해를 돕기 위해 비즈니스 로직을 호출한다는 표현 보다는, 비즈니스 로직
        이라 설명했다.
  - #### Model
    - 뷰에 출력할 데이터를 담아둔다. 뷰가 필요한 데이터를 모두 모델에 담아서 전달해주는 덕분에 뷰는 비즈니스 로
      직이나 데이터 접근을 몰라도 되고, 화면을 렌더링 하는 일에 집중할 수 있다.
  - #### View
    - 모델에 담겨있는 데이터를 사용해서 화면을 그리는 일에 집중한다. 여기서는 HTML을 생성하는 부분을 말한다.
  
  - **'Front Controller'** 의 등장 => Spring MVC의 'DispatchServlet'이 이 패턴임
    - Controller가 전부 따로 분리되어 있어 공통로직을 처리하기가 번거롭다.
    - 따라서, 각각의 Controller로 배분하는 수문장 역할을 하는 'Front Controller'가 필요하다.
    - Front Controller만 서블릿이 필요하다. good! 
    ![front-controller.png](img/front-controller.png)
  
  - #### V1 - Front Controller의 도입
    ![fc-v1.png](img/fc-v1.png)
    - Controller 인터페이스를 만들고, (다형성 이용)
      - Front Controller
        - /* 를 사용하여 모든 http 요청을 받는다.
        - 생성자로 각 Controller를 HashMap에 저장하고,
        - URI를 얻어서 그 Controller로 @Override 한다.
      - 세부 Controller 들을 구현한다.
        
  - #### V2 - View 분리
    ![fc-v2.png](img/fc-v2.png)
    - MyView 객체가 Controller -> View 로의 연결을 맡는다.
    - render 메서드를 생성한다.
      - dispather로 viewPath 받아서 forword 한다.
    - V1과 달리 MyView 객체에 viewPath 담아, 각 Controller에서 반환
    - Front Controller에서 view로 render 한다.
  
  - #### V3 - Model 추가
    ![fc-v3.png](img/fc-v3.png)
    - Servlet의 종속성을 제거하고, Model 이라는 객체를 직접 만들어본다.
    - viewPath에서 URI 겹치는 부분 공통화
    - spring을 사용하니 코드가 엄청 길다. 하지만, 유지보수하기는 좋은 패턴이 되었다!
  
  - #### V4 - 단순하고 실용적인 Controller
    ![fc-v4.png](img/fc-v4.png)
    - V3에서 ModelView 객체를 반환하는 것에서, 
    - 단순히 ViewName만 반환하도록 Refactor
    - model도 파라미터로 사용하여 Controller에서 로직 처리가능하게 하여 Refactor가 가능하였다.

  - #### V5 - 유연한 Controller
    ![fc-v5.png](img/fc-v5.png)
    - 여러가지 형태의 Controller를 사용하고 싶다...
    - **Adapter 패턴**을 적용하자!
      - `FrontController` -> `HandlerAdapter` -> `Adapter(Controller)`
    - 결과적으로, FrontController에서 Handler의 정보만 주입하면 여러가지 Controller를 사용할 수 있다.
      - Interface 다형성 덕분이다.

  - Annotation(@) 기반으로 Refactor 하면 더 편하게 MVC 패턴을 다룰 수 있을 것이다.
    - Spring MVC가 @기반으로 설계되어 있다.

- ### Spring MVC
  - java only MVC vs Spring MVC (비교)
  ![compare-mvc.png](img/compare-mvc.png)
  
  - #### 동작 순서
    1. **핸들러 조회**: 핸들러 매핑을 통해 요청 URL에 매핑된 핸들러(컨트롤러)를 조회한다.
    2. **핸들러 어댑터 조회**: 핸들러를 실행할 수 있는 핸들러 어댑터를 조회한다.
    3. **핸들러 어댑터 실행**: 핸들러 어댑터를 실행한다.
    4. **핸들러 실행**: 핸들러 어댑터가 실제 핸들러를 실행한다.
    5. **ModelAndView 반환**: 핸들러 어댑터는 핸들러가 반환하는 정보를 ModelAndView로
    6. **변환**해서 반환한다.
    7. **viewResolver 호출**: 뷰 리졸버를 찾고 실행한다.
       - JSP의 경우: `InternalResourceViewResolver` 가 자동 등록되고, 사용된다.
    8. **View 반환**: 뷰 리졸버는 뷰의 논리 이름을 물리 이름으로 바꾸고, 렌더링 역할을 담당하는 뷰 객체를 반환한다.
       - JSP의 경우 `InternalResourceView(JstlView)` 를 반환하는데, 내부에 `forward()` 로직이 있다.
    9. **뷰 렌더링**: 뷰를 통해서 뷰를 렌더링 한다.

  - #### 주요 인터페이스 목록
    - 핸들러 매핑: `org.springframework.web.servlet.HandlerMapping`
    - 핸들러 어댑터: `org.springframework.web.servlet.HandlerAdapter`
    - 뷰 리졸버: `org.springframework.web.servlet.ViewResolver`
    - 뷰: `org.springframework.web.servlet.View`

  - ##### Controller를 실행하기 위해 필요한 2가지
    - **HandlerMapping(핸들러 매핑)**
      - 핸들러 매핑에서 이 컨트롤러를 찾을 수 있어야 한다.
      - ex. **스프링 빈의 이름으로 핸들러를 찾을 수 있는 핸들러 매핑**이 필요하다.
    - **HandlerAdapter(핸들러 어댑터)**
      - 핸들러 매핑을 통해서 찾은 핸들러를 실행할 수 있는 핸들러 어댑터가 필요하다.
      - ex. `Controller` 인터페이스를 실행할 수 있는 핸들러 어댑터를 찾고 실행해야 한다.
    - Spring의 아래 기능을 사용한다. **(0순위가 실무에서 대부분 사용하는 것임)**
      - **HandlerMapping**
        ```
        0 = RequestMappingHandlerMapping : 애노테이션 기반의 컨트롤러인 @RequestMapping에서 사용
        1 = BeanNameUrlHandlerMapping : 스프링 빈의 이름으로 핸들러를 찾는다.
        ```
      - **HandlerAdapter**
        ```
        0 = RequestMappingHandlerAdapter : 애노테이션 기반의 컨트롤러인 @RequestMapping에서 사용
        1 = HttpRequestHandlerAdapter : HttpRequestHandler 처리
        2 = SimpleControllerHandlerAdapter : Controller 인터페이스(애노테이션X, 과거에 사용) 처리
        ```
  - #### ViewResolver 동작 
    - 보통 `InternalResourceViewResolver`가 호출된다.
    1. **핸들러 어댑터 호출**
       - 핸들러 어댑터를 통해 `new-form` 이라는 논리 뷰 이름을 획득한다.
    2. **ViewResolver 호출**
       - `new-form` 이라는 뷰 이름으로 viewResolver를 순서대로 호출한다.
       - `BeanNameViewResolver` 는 `new-form` 이라는 이름의 스프링 빈으로 등록된 뷰를 찾아야 하는데 없다.
       - `InternalResourceViewResolver` 가 호출된다.
    3. **InternalResourceViewResolver**
       - 이 뷰 리졸버는 `InternalResourceView` 를 반환한다.
    4. **뷰 - InternalResourceView**
       - `InternalResourceView` 는 JSP처럼 포워드 `forward()` 를 호출해서 처리할 수 있는 경우에 사용한다.
    5. **view.render()**
       - `view.render()` 가 호출되고 `InternalResourceView` 는 `forward()` 를 사용해서 JSP를 실행한다.
  
  - #### 실무에서 사용하는 최종 Spring MVC 패턴
    - [SpringMemberControllerV3.java](src/main/java/com/example/spring_servlet/springmvc/v3/SpringMemberControllerV3.java)
    - 파일 하나로 위 MVC 패턴을 다 만들 수 있다!.. 개쩐다,,,
    - ViewName String으로 직접 반환
    - @RequestParam 사용
    - @RequestMapping -> @GetMapping, @PostMapping
    - 아래 속성값들도 꼭 참고! (prefix, suffix, debug ...)
      - [application.properties](src/main/resources/application.properties)