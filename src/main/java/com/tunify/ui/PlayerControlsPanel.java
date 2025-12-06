package com.tunify.ui;
import com.tunify.core.*;
import com.tunify.services.*;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
/* Demonstrates IO, Exception Handling, Lambda, Delegation events */
public class PlayerControlsPanel extends JPanel {
 private JButton open=new JButton("Open WAV");
 private JButton play=new JButton("Play");
 private JSlider bar=new JSlider();
 private Clip clip;
 private LyricsViewer lv; private TranslationViewer tv;
 public PlayerControlsPanel(LyricsViewer l,TranslationViewer t){
  lv=l; tv=t;
  setLayout(new FlowLayout());
  add(open); add(play); add(bar);
  open.addActionListener(e -> choose());
  play.addActionListener(e -> { if(clip!=null) clip.start(); });
 }
 private void choose(){
  JFileChooser fc=new JFileChooser();
  if(fc.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
    File f=fc.getSelectedFile();
    try{
      AudioInputStream s=AudioSystem.getAudioInputStream(f);
      clip=AudioSystem.getClip(); clip.open(s);
    }catch(Exception ex){ ex.printStackTrace(); }
    String text=new SpeechToTextService().processAudio(f);
    lv.updateLyrics(text);
    String lang=new LanguageDetector().detect(text);
    tv.updateEnglish(new TranslatorService().toEnglish(text,lang));
    tv.updateTelugu(new TranslatorService().toTelugu(text,lang));
    tv.updateHindi(new TranslatorService().toHindi(text,lang));
  }
 }
}
