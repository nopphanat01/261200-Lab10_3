public class Main {
    public static void main(String[] args) {

        // สร้าง handlers
        Handler textHandler = new TextFileHandler("Text Handler");
        Handler documentHandler = new DocumentFileHandler("Document Handler");
        Handler imageHandler = new ImageFileHandler("Image Handler");

        // สร้าง chain
        textHandler.setNext(documentHandler);
        documentHandler.setNext(imageHandler);

        // สร้างไฟล์ตัวอย่าง
        File textFile = new File("README.txt", "text", "/home/docs");
        File docFile = new File("Document.doc", "document", "/home/docs");
        File imageFile = new File("Picture.jpg", "image", "/home/images");
        File audioFile = new File("Song.mp3", "audio", "/home/audio");

        // ทดสอบ
        System.out.println("Processing text file:");
        textHandler.process(textFile); // เริ่มจากตัวแรก

        System.out.println("Processing document file:");
        textHandler.process(docFile);

        System.out.println("Processing image file:");
        textHandler.process(imageFile);

        System.out.println("Processing audio file:");
        textHandler.process(audioFile); // ไม่มี handler รองรับ
    }
}