class RLEIterator {
    private final int[] encoding;
    private int i=0;
    private int used = 0;

    public RLEIterator(int[] encoding) {
        this.encoding = encoding;
    }
    
    public int next(int n) {
        while(encoding.length > i){
            int remaining = encoding[i] - used;
            if(remaining < n){
                n -= remaining;
                i+=2;
                used=0;
            }else{
                used += n;
                return encoding[i+1];
            }
        }
        return -1;
    }
}

/**
 * Your RLEIterator object will be instantiated and called as such:
 * RLEIterator obj = new RLEIterator(encoding);
 * int param_1 = obj.next(n);
 */