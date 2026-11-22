package Chapter_4.Queue.CircularQueue;

import javax.imageio.metadata.IIOMetadataFormatImpl;

public class CircularQueueImplementation {
    public static void main(String[] args) {
        CircularQueue<String> names = new CircularQueue<>(5);
        System.out.println("---------Before  enqueue------------");
        System.out.println("Size: "+names.getSize());
        System.out.println("Is Empty: "+names.IsEmpty());
        System.out.println("Is Full: "+names.IsFull());

        System.out.println("---------  Enqueue------------");
        System.out.println("Enqueue : Ali ");
        names.enqueue("Ali");
        System.out.println("Enqueue : Shadi ");
        names.enqueue("Shadi");
        System.out.println("Enqueue : Ahmad ");
        names.enqueue("Ahmad");
        System.out.println("Enqueue : Foad ");
        names.enqueue("Foad");
        System.out.println("Enqueue : Kamal ");
        names.enqueue("Kamal");

        System.out.println("Try to Enqueue when array full ");
        names.enqueue("Iyed");

        System.out.println("--------- dequeue------------");
        int namesSize =names.getSize();
        for (int i = 0; i < namesSize; i++) {
            System.out.println("Item: "+ names.dequeue());
        }

        System.out.println("--------- after  enqueue------------");
        System.out.println("Size: "+names.getSize());
        System.out.println("Is Empty: "+names.IsEmpty());
        System.out.println("Is Full: "+names.IsFull());


    }
}
