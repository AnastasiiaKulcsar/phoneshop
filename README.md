# PhoneShop

Write a class `PhoneShop` to manage a shop that sells phones and cases to protect the phones.

## Instance Variables 

The class has the following instance variables:

- A `String` to identify the owner of the shop
- An integer with the number of phones in stock
- An integer with the number of cases in stock

## Constructor

Define a constructor with the following signature:
`public PhoneShop(String owner)`

## Methods

The class contains the following methods:

- Getter methods for the instance variables:
`public String getOwner()`
`public int getPhoneStock()`
`public int getPhoneCaseStock()`

- Methods to fill up the stock for phones or cases:
`public void addCases(int number)`
`public void addPhones(int number)`

- Define methods to reduce the stock when a phone or a case is sold. It returns `OK` when everything went well, and `NOK` in case there are not enough phones or cases in the stock.
`public String sellPhone()`
`public String sellPhoneCase()`

### Switching Java -> Kotlin
_@Kotlin: To switch the repo to Kotlin, modify the provided pipeline file '.gitlab-ci.yml' like shown below._
```
image: maven:3-eclipse-temurin
 
build:
  stage: build
  script:
    - mvn compile -PKotlin
 
test:
  stage: test
  script:
    - mvn test -PKotlin
```
