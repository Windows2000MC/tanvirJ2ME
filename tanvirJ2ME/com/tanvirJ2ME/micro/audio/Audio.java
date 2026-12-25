
//tanvirJ2ME API
//An optional J2ME API for easy coding in 'janky' ways
//'audio' package for basic audio engines
//Reqires JSR-135 MMAPI (Mobile Media API) to work
//Public Audio Engine (.mid/.wav/.amr)
//Use this for adding sound in your game
//Tanvir Islam
//Windows2000MC
//Protected under GPL-3.0 Licence

package com.tanvirJ2ME.micro.audio;

import com.tanvirJ2ME.micro.audio.*;

public final class Audio {

//Info
private static final String jsr="tanvirJ2ME-135";
private static final String version="1.0";
//File formats
private static final String mid="mid";
private static final String wav="wav";
private static final String wave="wave";
private static final String amr="amr";
//Engines
private MIDIEngine MIDI;
private WAVEngine WAV;
private AMREngine AMR;

public Audio() {
MIDI=new MIDIEngine();
WAV=new WAVEngine();
AMR=new AMREngine();
}

public void playAudio(String locate, int loopCount) {
String audioSource=locate;
String ext=getExtension(locate);
if (ext.equals(mid)) { // Use this for music
MIDI.playPublicMIDI(audioSource,loopCount);
}
if (ext.equals(wav) || ext.equals(wave)) { // Use this for Sound effects
WAV.playPublicWAVE(audioSource,loopCount);
}
if (ext.equals(amr)) { // Use this for low-quality voice messages or music
AMR.playPublicAMR(audioSource,loopCount); 
}
}

public void stopAudio() {
MIDI.stopPublicMIDI();
WAV.stopPublicWAVE();
AMR.stopPublicAMR();
}

public void killEngine() {
MIDI=null;
WAV=null;
AMR=null;
}

private final String getExtension(String source) {
return source.substring(source.lastIndexOf('.')+1);
}
}










