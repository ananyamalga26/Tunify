package com.tunify.services;
/* Simple language detection */
public class LanguageDetector{
 public String detect(String t){
  if(t.contains("ా")) return "te";
  if(t.contains("ा")) return "hi";
  return "en";
 }
}
