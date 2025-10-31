package com.service;

import java.util.List;

import com.model.User;

public interface ServiceParent {
 public void save(User user);
 public List<User>getAll();
 public List<User>search(String name);
 public void detele(int id);
 public void update(int id,User user);
 public User getUser(int id);
}
