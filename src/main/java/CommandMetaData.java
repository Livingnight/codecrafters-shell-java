import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommandMetaData {

  private String pathSeparator;
  private List<String> pathValues;
  private List<String> commandSubStrings;
  private boolean fileExists;
  private boolean fileIsExecutable;
  private String pathToCommand;
  private Set<String> builtins;
  private String firstArg;
  private String secondArg;
  private List<String> argsAfterCommand;

  public CommandMetaData() {
    this.pathValues = new ArrayList<>();
    this.fileExists = false;
    this.fileIsExecutable = false;
    this.builtins = new HashSet<>();
    this.argsAfterCommand = new ArrayList<String>();
  }

  public String getPathSeparator() {
    return pathSeparator;
  }

  public void setPathSeparator(String pathSeparator) {
    this.pathSeparator = pathSeparator;
  }

  public List<String> getPathValues() {
    return pathValues;
  }

  public void setPathValues(List<String> pathValues) {
    this.pathValues = pathValues;
  }

  public boolean isFileExists() {
    return fileExists;
  }

  public void setFileExists(boolean fileExists) {
    this.fileExists = fileExists;
  }

  public boolean isFileIsExecutable() {
    return fileIsExecutable;
  }

  public void setFileIsExecutable(boolean fileIsExecutable) {
    this.fileIsExecutable = fileIsExecutable;
  }

  public String getPathToCommand() {
    return pathToCommand;
  }

  public void setPathToCommand(String pathToCommand) {
    this.pathToCommand = pathToCommand;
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

  public List<String> getCommandSubStrings() {
    return commandSubStrings;
  }

  public void setCommandSubStrings(List<String> commandSubStrings) {
    this.commandSubStrings = commandSubStrings;
  }
}
