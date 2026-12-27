
class MedianFinder {

    PriorityQueue<Integer> lMaxH;
    PriorityQueue<Integer> rMinH;

    public MedianFinder() {
        lMaxH = new PriorityQueue<>(Collections.reverseOrder());
        rMinH = new PriorityQueue<>();
    }

    public void addNum(int num) {

        if(lMaxH.isEmpty() || num <= lMaxH.peek()) {
            lMaxH.add(num);
        } else {
            rMinH.add(num);
        }

        if(lMaxH.size() > rMinH.size() + 1) {
            rMinH.add(lMaxH.poll());
        } 
        else if(rMinH.size() > lMaxH.size()) {
            lMaxH.add(rMinH.poll());
        }
    }

    public double findMedian() {

        if(lMaxH.size() == rMinH.size()) {
            return ((double) lMaxH.peek() + rMinH.peek()) / 2;
        } 
        else {
            return lMaxH.peek();
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */