package itk;

public class OwnStringBuilder {

    private final HistoryString historyString;
    private final ContentCurrentState contentCurrentState;

    public OwnStringBuilder() {
        historyString = new HistoryString();
        contentCurrentState = new ContentCurrentState();
    }

    public void put(String str) {
        byte[] contentRequestString = str.getBytes();
        historyString.saveSnapshot(new StringBuilderSnapshot(contentCurrentState.getCurrentContent()));
        contentCurrentState.appendStringContent(contentRequestString);
    }

    public void clearRange(int startIndexString, int endIndexInclusiveString) {
        historyString.saveSnapshot(new StringBuilderSnapshot(contentCurrentState.getCurrentContent()));
        contentCurrentState.removeFromCurrentString(startIndexString, endIndexInclusiveString);
    }

    public void insert(int insertAfterIndex, String str) {
        historyString.saveSnapshot(new StringBuilderSnapshot(contentCurrentState.getCurrentContent()));
        contentCurrentState.insertToCurrentString(insertAfterIndex, str);
    }

    public void undoLastOperation() {
        StringBuilderSnapshot undo = historyString.undo();
        contentCurrentState.setContentStringState(undo.getContentStringState());
        contentCurrentState.setCapacity(undo.getContentStringState().length);
    }

    public String result() {
        return new String(contentCurrentState.getCurrentContent());
    }
}
