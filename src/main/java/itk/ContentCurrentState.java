package itk;

public class ContentCurrentState {

    private int capacity = 0;
    private byte[] contentStringState;

    public ContentCurrentState() {
        contentStringState = new byte[capacity];
    }

    public void appendStringContent(byte[] content) {
        byte[] tempContent = contentStringState;
        capacity += content.length;
        contentStringState = new byte[capacity];
        System.arraycopy(tempContent, 0, contentStringState, 0, tempContent.length);
        System.arraycopy(content, 0, contentStringState, tempContent.length, content.length);
    }

    byte[] getCurrentContent() {
        return contentStringState;
    }

    public void removeFromCurrentString(int startIndexString, int endIndexInclusiveString) {
        byte[] tempContent = contentStringState;
        capacity -= (endIndexInclusiveString - startIndexString);
        contentStringState = new byte[capacity];

        System.arraycopy(tempContent, 0, contentStringState, 0, startIndexString);
        System.arraycopy(tempContent, endIndexInclusiveString, contentStringState, startIndexString, tempContent.length - endIndexInclusiveString);
    }

    public void insertToCurrentString(int insertAfterIndex, String str) {
        byte[] tempContent = contentStringState;
        capacity += str.length();
        contentStringState = new byte[capacity];
        System.arraycopy(tempContent, 0, contentStringState, 0, insertAfterIndex + 1);
        System.arraycopy(str.getBytes(), 0, contentStringState, insertAfterIndex , str.length());
        System.arraycopy(tempContent, insertAfterIndex, contentStringState, str.length() + insertAfterIndex, tempContent.length - insertAfterIndex);
    }

    public void setContentStringState(byte[] contentStringState) {
        this.contentStringState = contentStringState;
    }

    public void setCapacity(int length) {
        capacity = length;
    }
}
