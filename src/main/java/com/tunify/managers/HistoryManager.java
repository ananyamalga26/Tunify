package com.tunify.managers;
import java.util.*;
/* Generics + Collections Framework */
public class HistoryManager<T>{
 private List<T> history=new ArrayList<>();
 public void add(T item){ history.add(item); }
 public List<T> get(){ return history; }
}
