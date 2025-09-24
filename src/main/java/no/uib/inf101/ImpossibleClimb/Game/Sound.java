package no.uib.inf101.ImpossibleClimb.Game;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
  
  Clip clip;
  URL soundURL[] = new URL[10];
  
  public Sound() {
    soundURL[0] = getClass().getResource("/Sounds/Background/backgroundMusic2.wav");
    soundURL[1] = getClass().getResource("/Sounds/Player/jump.wav");
    soundURL[2] = getClass().getResource("/Sounds/Items/cheeseCollect.wav");
    soundURL[3] = getClass().getResource("/Sounds/Game/victory.wav");
    soundURL[4] = getClass().getResource("/Sounds/Items/bigCheeseCollect.wav");
    soundURL[5] = getClass().getResource("/Sounds/Items/bigCheeseEat.wav");
    soundURL[6] = getClass().getResource("/Sounds/Game/gameOver.wav");
    soundURL[7] = getClass().getResource("/Sounds/Player/bump.wav");
    soundURL[8] = getClass().getResource("/Sounds/Game/womanLaugh.wav");
    soundURL[9] = getClass().getResource("/Sounds/Game/gameOpening.wav");
    
  }
  
  protected void setFiles(int i) {
    
    try {
      
      AudioInputStream audioInputStream =  AudioSystem.getAudioInputStream(soundURL[i]);
      clip = AudioSystem.getClip();
      clip.open(audioInputStream);
      
    } catch(Exception e) {
      
    }
  }
  
  protected void play() {
    
    clip.start();
  }
  
  protected void loop() {
    
    clip.loop(Clip.LOOP_CONTINUOUSLY);
  }
  
  protected void stop() {
    
    clip.stop();
  }
}
