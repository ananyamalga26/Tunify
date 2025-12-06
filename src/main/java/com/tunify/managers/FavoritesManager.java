package com.tunify.managers;
import java.util.*;
/* TreeSet usage + Collections */
public class FavoritesManager{
 private Set<String> fav=new TreeSet<>();
 public void add(String s){ fav.add(s); }
 public void remove(String s){ fav.remove(s); }
 public Set<String> getAll(){ return fav; }
}
