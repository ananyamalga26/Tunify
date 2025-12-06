package com.tunify.ui;
import com.tunify.core.*;
import javax.swing.*;
import java.awt.*;
/* Polymorphism when used via BaseComponent reference */
public class TranslationViewer extends BaseComponent{
 private JTextArea e=new JTextArea(), t=new JTextArea(), h=new JTextArea();
 public TranslationViewer(){
  setLayout(new GridLayout(3,1));
  setup(e,"English"); setup(t,"Telugu"); setup(h,"Hindi");
 }
 private void setup(JTextArea a,String title){
  a.setText(title+":
");
  a.setEditable(false);
  a.setBackground(AppTheme.PANEL_DARK);
  a.setForeground(AppTheme.TEXT_PRIMARY);
  add(new JScrollPane(a));
 }
 public void updateEnglish(String s){e.setText(s);}
 public void updateTelugu(String s){t.setText(s);}
 public void updateHindi(String s){h.setText(s);}
 @Override public void refresh(){}
}
