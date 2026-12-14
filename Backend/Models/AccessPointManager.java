class AccessPointManager{
    class ApNode{
        private String key;
        private Ap value;
        private ApNode next;
        
        public ApNode(String key ,  Ap value){
            this.key = key;
            this.value = value;
        }
    }
    private ApNode[] hashMap;
    private int size;
    private int capacity;

    public AccessPointManager(int capacity){
        if(capacity <=0){
            throw new IllegalArgumentException("invalid capacity");
        }
        this.capacity = capacity;
        this.size = 0;
        this.hashMap = new ApNode[capacity];
    }

    public int hash(String key){
        return Math.floorMod(key.hashCode(), capacity);
    }
    public boolean addAp(String key , Ap value){
        

    }
}