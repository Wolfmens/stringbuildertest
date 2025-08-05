package itk;

public class StringBuilderSnapshot {

    private final byte[] contentStringState;

    public StringBuilderSnapshot(byte[] contentStringState) {
        this.contentStringState = contentStringState;
    }

    public byte[] getContentStringState() {
        return contentStringState;
    }
}
