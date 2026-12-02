package org.fastcampus.student_management.domain;

public class Student {

  private final String name;
  private final int age;
  private final String address;
  private boolean activated;

  public Student(String name, int age, String address) {
    if (name == null || name.isEmpty()) {
      throw new IllegalArgumentException("이름은 필수 입력값입니다.");
    }

    this.name = name;
    this.age = age;
    this.address = address;
    this.activated = true;
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public String getAddress() {
    return address;
  }

  //가독성이 안 좋아짐
  //setter는 객체지향에서 캡슐화를 떨어트리기 때문에 비추
//  public void setActivated(boolean activated) {
//    if(activated != this.activated){
//      this.activated = activated;
//    }
//
//    if(activated && this.activated){
//      throw new IllegalArgumentException();
//    }
//
//    if(!activated && !this.activated){
//      throw new IllegalArgumentException();
//    }
//  }


  public void activate() {
    if(this.activated){
      throw new IllegalArgumentException();
    }

    this.activated = true;
  }

  public void deactivate() {
    if(!this.activated){
      throw new IllegalArgumentException();
    }

    this.activated = false;

  }

  public boolean isActivate() {
    return activated;
  }
}
