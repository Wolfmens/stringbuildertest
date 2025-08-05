package itk;

import java.util.ArrayList;
import java.util.List;

public class HistoryString {

    private List<StringBuilderSnapshot> snaphots = new ArrayList<>();

    public void saveSnapshot(StringBuilderSnapshot sb) {
        snaphots.add(sb);
    }

    public StringBuilderSnapshot undo() {
       return snaphots.remove(snaphots.size() - 1);
    }

    public boolean isHistoryEmpty() {
        return snaphots.isEmpty();
    }

}
