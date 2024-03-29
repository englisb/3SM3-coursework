package shortestPaths;

public class Queue {
    int start = 0, end = 0;
    int[] queue;

    public Queue(Graph g){
        queue = new int[g.size];
    }

    public void enqueue(int vertexIndex){
        queue[end] = vertexIndex;
        end++;
    }

    public int dequeue(){
        int ret = queue[start];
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
