package pr09;

public class FileStatistics {
  private final long lines;
  private final long words;
  private final long characters;

  public FileStatistics(long lines, long words, long characters) {
    this.lines = lines;
    this.words = words;
    this.characters = characters;
  }

  public long getLines() {
    return lines;
  }

  public long getWords() {
    return words;
  }

  public long getCharacters() {
    return characters;
  }

  @Override
  public String toString() {
    return "Строк: " + lines + " | Слов: " + words + " | Символов: " + characters;
  }
}
