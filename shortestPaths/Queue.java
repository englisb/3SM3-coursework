package shortestPaths;

public class Queue {
    int start = 0, end = 0;
    Vertex[] queue;

    public Queue(int s){
        queue = new Vertex[s];
    }

    public void enqueue(Vertex vertex){
        queue[end] = vertex;
        end++;
    }

    public Vertex dequeue(){
        Vertex ret = queue[start];
        start++;
        return ret;
    }

    public boolean isEmpty(){
        if (start == end) {
            return true;
        }

        return false;
    }

}
