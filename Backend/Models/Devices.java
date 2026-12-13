class devices{
    private String Id;
    public devices next;

    public devices(String id){
        this.Id = id;
        this.next = null;
    }

    public String getId(){
        return Id;
    }
}