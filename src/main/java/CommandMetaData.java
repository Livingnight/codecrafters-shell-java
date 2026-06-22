import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommandMetaData {

  private boolean fileExists;
  private boolean fileIsExecutable;
  private String input;
  private String pathToCommand;
  private Set<String> builtins;
  private String firstArg;
  private String secondArg;
  private List<String> argsAfterCommand;

  public CommandMetaData() {
    this.fileExists = false;
    this.fileIsExecutable = false;
    this.builtins = new HashSet<>();
    this.argsAfterCommand = new ArrayList<String>();
  }

  public CommandMetaData(String input, String pathToCommand) {
    this.fileExists = false;
    this.fileIsExecutable = false;
    this.input = input;
    this.pathToCommand = pathToCommand;
    this.builtins = new HashSet<String>();
    this.argsAfterCommand = new ArrayList<>();
  }

  public boolean getFileExists() {
    return this.fileExists;
  }

  public void setFileExists(boolean exists) {
    this.fileExists = exists;
  }

  public boolean getFileIsExecutable() {
    return this.fileIsExecutable;
  }

  public void setFileIsExecutable(boolean executable) {
    this.fileIsExecutable = executable;
  }

  public String getInput() {
    return this.input;
  }

  public void setInput(String inputFromUser) {
    this.input = inputFromUser;
  }

  public String getPathToCommand() {
    return this.pathToCommand;
  }

  public void setPathToCommand(String path) {
    this.pathToCommand = path;
  }

  public Set<String> getBuiltins() {
    return builtins;
  }

  public void setBuiltins(Set<String> builtins) {
    this.builtins = builtins;
  }

  public String getFirstArg() {
    return firstArg;
  }

  public void setFirstArg(String firstArg) {
    this.firstArg = firstArg;
  }

  public String getSecondArg() {
    return secondArg;
  }

  public void setSecondArg(String secondArg) {
    this.secondArg = secondArg;
  }

  public List<String> getArgsAfterCommand() {
    return argsAfterCommand;
  }

  public void setArgsAfterCommand(List<String> argsAfterCommand) {
    this.argsAfterCommand = argsAfterCommand;
  }
}
