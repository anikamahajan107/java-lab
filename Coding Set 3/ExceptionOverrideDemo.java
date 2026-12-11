import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExceptionOverrideDemo {
    static class FileProcessor {
        protected String fileName;
        FileProcessor(String fileName) { this.fileName = fileName; }
        public void process() throws IOException {
            System.out.println("Processing " + fileName);
        }
        public void process(String name) throws IOException {
            fileName = name;
            process(); 
        }
        public void process(String name, String mode) throws IOException {
            System.out.println("Mode: " + mode);
            process(name);
        }
    }
    static class TextProcessor extends FileProcessor {
        TextProcessor(String fileName) { super(fileName); }
        @Override public void process() throws FileNotFoundException {
            if (!Files.exists(Path.of(fileName))) throw new FileNotFoundException(fileName);
            System.out.println("Reading text file: " + fileName);
        }
    }
    static class ImageProcessor extends FileProcessor {
        ImageProcessor(String fileName) { super(fileName); }
        @Override public void process() {
            try {
                long bytes = Files.size(Path.of(fileName));
                System.out.println("Processing image " + fileName + " (" + bytes + " bytes)");
            } catch (IOException exception) {
                System.out.println("Image could not be processed: " + exception.getMessage());
            }
        }
    }
    public static void main(String[] args) {
        FileProcessor text = new TextProcessor("missing.txt");
        try {
            text.process();
            text.process("another-missing.txt", "preview");
        } catch (IOException exception) {
            System.out.println("Text processing error handled: " + exception.getMessage());
        }
        FileProcessor image = new ImageProcessor("missing-image.png");
        image.process();
    }
}
