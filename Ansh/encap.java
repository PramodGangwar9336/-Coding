class enc{
    private int value;
    public void setValue(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }
}class encap{
    public static void main(String args[]){
        enc obj = new enc();
        obj.setValue(10); 
        System.out.println(obj.getValue());
    }
}