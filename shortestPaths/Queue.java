package shortestPaths;

public class Queue {
    int start = 0, end = 0, size = 0, max;
    Vertex[] queue;

    public Queue(int s){
        max = s;
        queue = new Vertex[max];
    }

    public void enqueue(Vertex vertex){
        if (size == max)
            return;

        queue[end] = vertex;
        end++;
        size++;
    }

    public Vertex dequeue(){
        if (isEmpty())
            return null;

        Vertex ret = queue[start];
        start = (start + 1) % max;
        size--;
        return ret;
    }

    public boolean isEmpty(){
        if (start == end) {
            return true;
        }

        return false;
    }

}
