package com.tunify.core;
import com.tunify.ui.*;
import javax.swing.*;
import java.awt.*;
/* Demonstrates MVC Controller + Swing */
public class TunifyApp {
 public static void launchApp() {
  SwingUtilities.invokeLater(() -> {
   JFrame f=new JFrame("Tunify Final");
   f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   f.setSize(1100,650);
   JSplitPane sp=new JSplitPane();
   LyricsViewer lv=new LyricsViewer();
   TranslationViewer tv=new TranslationViewer();
   sp.setLeftComponent(lv);
   sp.setRightComponent(tv);
   f.add(new TopBar(),BorderLayout.NORTH);
   f.add(sp,BorderLayout.CENTER);
   f.add(new PlayerControlsPanel(lv,tv),BorderLayout.SOUTH);
   f.setVisible(true);
  });
 }
}
