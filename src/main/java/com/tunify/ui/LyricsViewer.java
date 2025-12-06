package com.tunify.ui;
import com.tunify.core.*;
import javax.swing.*;
import java.awt.*;
/* Encapsulation + Inheritance */
public class LyricsViewer extends BaseComponent {
 private JTextArea area=new JTextArea();
 public LyricsViewer(){
  setLayout(new BorderLayout());
  area.setEditable(false);
  area.setLineWrap(true);
  area.setBackground(AppTheme.BG_DARK);
  area.setForeground(AppTheme.TEXT_PRIMARY);
  add(new JScrollPane(area),BorderLayout.CENTER);
 }
 public void updateLyrics(String t){ area.setText(t); }
 @Override public void refresh(){}
}
