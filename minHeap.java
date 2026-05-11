public class minHeap {
    Stock [] heap;
    int size;

    minHeap(int capacity){
        heap=new Stock[capacity];
        size =0;
    }

    //update ekleyelim.

//

    void insert(String name, int price){
        Stock s = new Stock(name,price);
        heap[size]=s;
        int current =size;
        size++;

        while(current >0){
            int parent= (current -1)/2;
            if(heap[parent].price<=heap[current].price)
                break;
            swap (current,parent);

            current =parent;
        }
    }
    Stock deleteMin(){
        if (size == 0) return null;
        Stock min=heap[0];

        heap[0]=heap[size-1];
        size--;

        heapifyDown(0);
        return min;
    }
    public void updatePrice(String name, int newPrice) {
        //linear search
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (heap[i].name.equals(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) return;
        int oldPrice = heap[index].price;
        heap[index].price = newPrice;

        if (newPrice > oldPrice) {
            heapifyDown(index);
        } else if (newPrice < oldPrice) {
            heapifyUp(index);
        }


    }
    void heapifyDown(int i){
        while(true){
            int left= 2*i +1;
            int right=2*i+2;
            int smallest=i;

            if(right<size && heap[right].price< heap[smallest].price)
                smallest=right;

            if(right< size && heap[left].price< heap[smallest].price)
                smallest= left;


            if(smallest==i)
                break;
            swap(i, smallest);
            i=smallest;
        }
    }
    void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;

            if (heap[index].price < heap[parent].price) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }
    void swap(int a, int b){
        Stock temp=heap[a];
        heap[a]=heap[b];
        heap[b]=temp;
    }



}
