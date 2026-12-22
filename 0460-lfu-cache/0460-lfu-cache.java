class LFUCache {
    private final int capacity;
    private final Map<Integer, LinkedHashSet<Integer>> freqMap = new HashMap<>();
    private final Map<Integer, Node> nodeList = new HashMap<>();
    private int minFreq = 0;

    public class Node {
        int key;
        int val;
        int freq;

        public Node(int key, int val, int freq) {
            this.key = key;
            this.val = val;
            this.freq = freq;
        }
    }

    public LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        if (nodeList.containsKey(key)) {
            Node root = nodeList.get(key);
            int oldfreq = root.freq;
            LinkedHashSet<Integer> bucket = freqMap.get(oldfreq);
            bucket.remove(key);
            if (oldfreq == minFreq && bucket.size() == 0) {
                minFreq++;
            }
            root.freq++;
            freqMap.computeIfAbsent(root.freq, k -> new LinkedHashSet<>()).add(key);
            return root.val;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (capacity == 0) {
            return;
        }

        if (nodeList.containsKey(key)) {
            Node root = nodeList.get(key);
            int oldfreq = root.freq;
            LinkedHashSet<Integer> bucket = freqMap.get(oldfreq);
            bucket.remove(key);
            if (oldfreq == minFreq && bucket.size() == 0) {
                minFreq++;
            }
            root.freq++;
            root.val = value;
            freqMap.computeIfAbsent(root.freq, k -> new LinkedHashSet<>()).add(key);
        } else {
            if (nodeList.size() == capacity) {
                LinkedHashSet<Integer> minBucket = freqMap.get(minFreq);
                int evictedKey = minBucket.iterator().next();
                minBucket.remove(evictedKey);
                nodeList.remove(evictedKey);
            }
            Node root = new Node(key, value, 1);
            freqMap.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
            nodeList.put(key, root);
            minFreq = 1;
        }
    }
}
