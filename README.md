# JPA JSON Converter / JPA JSON 변환기

[ENG](#eng) | [KR](#kr)

## ENG

### Project structure

```text
pom.xml
src/main/java/io/github/parkwoong/gateway/Application.java
src/main/java/io/github/parkwoong/gateway/JsonRecordController.java
src/main/java/io/github/parkwoong/gateway/record/JsonRecord.java
src/main/java/io/github/parkwoong/gateway/record/JsonRecordRepository.java
src/main/java/io/github/parkwoong/gateway/config/HashMapConverter.java
src/main/resources/application.properties
src/test/java/io/github/parkwoong/gateway/ConverterTest.java
```

### Code explanation

HashMapConverter implements JPA AttributeConverter. JsonRecord has one Map field that JPA stores
as a JSON string in H2 and reads back as a Map. JsonRecordController provides save and read APIs.
ConverterTest checks the raw JSON column in H2, repository conversion, and the HTTP API.

### Run and test

Use JDK 8 and Maven 3.6.3+.

```sh
java -version
mvn clean verify
mvn spring-boot:run
```

The app listens on localhost:8080 and uses an in-memory H2 database.

#### Postman API

##### 1. Save a JSON record

**Request**

- Method: POST
- URL: http://localhost:8080/api/records
- Content-Type: application/json

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~

**Response**

- Status: 200 OK

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~

##### 2. Read it back from H2

**Request**

- Method: GET
- URL: http://localhost:8080/api/records/sample
- Body: none

**Response**

- Status: 200 OK

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~

## KR

### 프로젝트 구조

```text
pom.xml
src/main/java/io/github/parkwoong/gateway/Application.java
src/main/java/io/github/parkwoong/gateway/JsonRecordController.java
src/main/java/io/github/parkwoong/gateway/record/JsonRecord.java
src/main/java/io/github/parkwoong/gateway/record/JsonRecordRepository.java
src/main/java/io/github/parkwoong/gateway/config/HashMapConverter.java
src/main/resources/application.properties
src/test/java/io/github/parkwoong/gateway/ConverterTest.java
```

### 코드 설명

HashMapConverter가 JPA AttributeConverter를 구현한다. JsonRecord의 Map 필드를
H2에 JSON 문자열로 저장하고 다시 Map으로 읽는다. JsonRecordController는 저장·조회
API를 제공한다. ConverterTest가 H2 컬럼의 JSON 문자열, 저장소 변환과 HTTP API를 확인한다.

### 실행과 테스트

JDK 8, Maven 3.6.3 이상 사용. 저장소 루트에서 실행.

```sh
java -version
mvn clean verify
mvn spring-boot:run
```

앱은 localhost:8080에서 실행되며 메모리 H2 데이터베이스를 사용한다.

#### Postman API

##### 1. JSON 레코드 저장

**요청**

- 메서드: POST
- URL: http://localhost:8080/api/records
- Content-Type: application/json

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~

**응답**

- 상태: 200 OK

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~

##### 2. H2에서 다시 조회

**요청**

- 메서드: GET
- URL: http://localhost:8080/api/records/sample
- 본문: 없음

**응답**

- 상태: 200 OK

~~~json
{
  "id": "sample",
  "attributes": {
    "page": 1,
    "enabled": true
  }
}
~~~
