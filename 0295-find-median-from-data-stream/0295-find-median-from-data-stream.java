class MedianFinder {

    PriorityQueue<Integer> left;
    PriorityQueue<Integer> right;

    public MedianFinder() {
        left = new PriorityQueue<>((a, b) -> b-a); // max heap because it will gives us maximum

        right = new PriorityQueue<>(); // mi heap becuase it will gives us minimum

        // if the left's size > right's then we should say that the overall size is odd and we will return the peek of left beacuse it will return the maximum element which is less than than all the elements from its right which is in right heap which means its a mid one in sorted order

        // if both sizes are equal then we have to take peek from left heap which is maximum from all elements in left and peek from right heap because it is less than all elements in right heap and return median of them

    }
    
    public void addNum(int num) {
        if(left.isEmpty() || num <= left.peek()){
            left.offer(num);
        }else{
            right.offer(num);
        }

        if(left.size()==right.size() || left.size()==right.size()+1){
            return;
        }else if(left.size() > right.size()+1){

            while(left.size()!=right.size() && left.size()!=right.size()+1){
                right.offer(left.poll());
            }

        }else if(right.size() > left.size()){
            while(left.size()!=right.size() && left.size()!=right.size()+1){
                left.offer(right.poll());
            }
        }
    }
    
    public double findMedian() {
        if(left.size() > right.size()){
            return left.peek();
        }

        return ((double)left.peek()+right.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */