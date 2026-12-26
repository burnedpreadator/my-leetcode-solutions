class TimeMap {
    private static class Pair{
        public int timestamp = 0;
        public String value = null;

        public Pair(int timestamp, String value){
            this.timestamp = timestamp;
            this.value = value;
        }
    }
    public Map<String, List<Pair>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key, new ArrayList<>());
        map.get(key).add(new Pair(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)){
            return "";
        }
        List<Pair> plist = map.get(key);
        int left = 0;
        int right = plist.size()-1;
        String result = "";
        while(left<=right){
            int mid = left+(right-left)/2;
            if(plist.get(mid).timestamp <= timestamp){
                result = plist.get(mid).value;
                left=mid+1;
            }else{
                right=mid-1;
            }
        }

        return result;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */