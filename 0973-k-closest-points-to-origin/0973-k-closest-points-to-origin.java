class Solution {
    public int[][] kClosest(int[][] points, int k) {
        record Item(long distSq, int[] point) {}
        PriorityQueue<Item> queue = new PriorityQueue<>(
            Comparator.comparingLong(Item::distSq)
        );
        for(int[] p : points){
            long distSq = (long) p[0] * p[0] + (long) p[1] * p[1];
            queue.offer(new Item(distSq, p));
        }
        
        int[][] kclosest = new int[k][];
        for(int i=0; i<k; i++){
            Item item = queue.poll();
            kclosest[i] = item.point();
        }

        return kclosest;
    }
}