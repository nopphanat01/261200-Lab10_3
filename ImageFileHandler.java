public class ImageFileHandler implements Handler {

    private Handler next; // handler ตัวถัดไป
    private String name;

    public ImageFileHandler(String name) {
        this.name = name;
    }

    public void setNext(Handler next) {
        this.next = next; // ตั้ง handler ถัดไป
    }

    public void process(File file) {
        if (file.getType().equals("image")) {
            System.out.println(name + " processed image file: " + file.getName());
        } else if (next != null) {
            next.process(file); // ส่งต่อถ้าไม่ใช่
        } else {
            System.out.println("No handler found for file: " + file.getName());
        }
    }
}