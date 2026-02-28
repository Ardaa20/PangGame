package main;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sounds {
	Clip clip;
	URL sounds[] = new URL[3];
	public Sounds() {
		sounds[0]= getClass().getResource("/entranceandgame.wav");
		sounds[1]= getClass().getResource("/levelComplete.wav");
		sounds[2]= getClass().getResource("/baloonPop.wav");
	}
	public void setFile(int i) {
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(sounds[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
		}catch(UnsupportedAudioFileException | LineUnavailableException | IOException e) {
			System.out.println(e);
		}
	}
	public void play() {
		clip.start();
	}
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	public void stop() {
		clip.stop();
	}
}