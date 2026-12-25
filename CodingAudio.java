import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import com.tanvirJ2ME.micro.audio.*;

public class CodingAudio extents MIDlet implements CommandLister {

  private Display d;
  private Audio a;
  private Form f;
  private Command cmdExit;

  private static final String source="/music.mid";
  
  public CodingAudio() {
    a=new Audio();
    f=new Form("Test audio");
    f.append("Audio playing on tanvirJ2ME-135");
    f.addCommand(cmdExit);
    f.setCommandListener(this);
    cmdExit=new Command("Exit", Command.EXIT, 2);
  }

  protected void startApp() {
    d=Display.getDisplay(this);
    play();
    d.setCurrent(f);
  }

  protected void pauseApp() {}
  protected void destroyApp(boolean unconditional) {}

  private void play() {
    a.playAudio(source,-1);
  }

  private void exit() {
    a.stopAudio();
    a.killEngine();
    destroyApp(false);
    notifyDestroyed();
  }

  public void commandAction(Command c, Displayable dis) {
    if (c==cmdExit) {
      exit();
    }
  }
}
  
