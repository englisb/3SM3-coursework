package lab5;

public class Item {
    int weight, value;
    double ratio;

    Item(int w, int i, int v){
        weight = w; value = v;
        ratio = (double) (value) / weight;
    }    
}
