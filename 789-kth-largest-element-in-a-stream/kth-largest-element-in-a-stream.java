class KthLargest {
    int k;
PriorityQueue<Integer> pq;
    public KthLargest(int k, int[] nums) {
        this.k=k;
        pq=new PriorityQueue<>(k);
        for(int n:nums){
            add(n);
        }
    }
    
    public int add(int n) {
        if(pq.size()<k){
            pq.add(n);
        }
            else if(pq.peek()<n){
                pq.remove();
                pq.add(n);
            }
            return pq.peek();
        }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */