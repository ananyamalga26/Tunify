package com.tunify.services;
/* Polymorphism + Interface implementation */
public class TranslatorService implements Translatable {
 public String translate(String t,String l){ return "[Translated]\n"+t; }
 public String toEnglish(String t,String l){ return translate(t,l); }
 public String toTelugu(String t,String l){ return translate(t,l); }
 public String toHindi(String t,String l){ return translate(t,l); }
}
