package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NonNull;

@Entity
@Data
public class Student {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
  private long id;
 @NonNull
 private  String name;
 @NonNull
 private  String address;

 public Student() {
 }
}
