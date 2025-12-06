package com.tunify.ui;
import com.tunify.core.*;
import java.awt.*;
import javax.swing.*;
/* Inheritance: extends BaseComponent */
public class TopBar extends BaseComponent{
 JLabel title = new JLabel(" Tunify — Enhanced OOP Version");
 public TopBar(){
   setLayout(new BorderLayout());
   setBackground(AppTheme.PANEL_DARK);
   title.setForeground(AppTheme.TEXT_PRIMARY);
   add(title,BorderLayout.WEST);
 }
 @Override public void refresh(){}
}
