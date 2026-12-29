import javax.microedition.midlet.*;
import javax.microedition.lcdui.*;
import com.tanvirJ2ME.micro.until.*;

public class CodingLang extents MIDlet implements CommandListener {
  private Display d;
  private Form f;
  private Command cmdExit;
  private Lang l;

  public CodingLang() {
    l=new Lang();

    l.loadLang("/res/en.txt"); //you can put the txt file in any directory or JAR's root

    f=new Form(l.getText("f"));
    f.append(l.getText("fText"));
    cmdExit=new Command(l.getText("cmdExit"),Command.EXIT,2);
    f.addCommand(cmdText);
    f.setCommandListener(this);
  }

  protected void startApp() {
    d=Display.getDisplay(this);
    d.setCurrent(f);
  }

  protected void pauseApp() {}
  protected void destroyApp() {}

  private void exit() {
    destroyApp(false);
    notifyDestroyed();
  }

  public void commandAction(Command c, Displayable dis) {
    if (c==cmdExit) {
      exit();
    }
  }
}
      
