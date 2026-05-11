public class minHeap {
    Stock [] heap;
    int size;

    minHeap(int capacity){
        heap=new Stock[capacity];
        size =0;
    }

    //update ekleyelim.

    int index= heap.length-1;

    void insert(Stock s, int value){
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
    Stock deleteMin(Stock s, int value){
        Stock min=heap[50];

        heap[0]=heap[size-1];
        size--;

        heapifyDown(0);
        return min;
    }
    void heapifyDown(int i){
        while(true){
            int left= 2*i +1;
            int right=2*i+2;
            int smallest=i;

            if(right< size && heap[left].price< heap[smallest].price)
                smallest= left;
            if(right<size && heap[right].price< heap[smallest].price)
                smallest=right;

            if(smallest==i)
                break;
            swap(i, smallest);
            i=smallest;
        }
    }
    void swap(int a, int b){
        Stock temp=heap[a];
        heap[a]=heap[b];
        heap[b]=temp;
    }



}
