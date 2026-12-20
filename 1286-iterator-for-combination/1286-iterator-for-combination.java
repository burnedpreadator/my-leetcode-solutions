class CombinationIterator {
    private final Deque<String> comb = new ArrayDeque<>();

    public CombinationIterator(String characters, int combinationLength) {
        generateCombinations(0, characters, combinationLength, new StringBuilder());
    }
    
    public String next() {
        if(hasNext()){
            return comb.pop();
        }
        throw new java.util.NoSuchElementException();
    }
    
    public boolean hasNext() {
        return !comb.isEmpty();
    }

    private void generateCombinations(int start, String combinations, int n, StringBuilder current){
        int len = current.length();

        if(len >= n){
            comb.add(current.toString());
        }

        if (len == n) {
            return;
        }

        for(int i=start; i<combinations.length(); i++){
            current.append(combinations.charAt(i));
            generateCombinations(i+1, combinations, n, current);
            current.deleteCharAt(current.length() - 1);
        }
    }
}

/**
 * Your CombinationIterator object will be instantiated and called as such:
 * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
 * String param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */