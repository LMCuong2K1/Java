public class Test {
    public static void main(String[] args) {
        Dictionary<String,String> d1 = new Dictionary<>("Key","Value");
        Dictionary<String,String>[] tuDienAnhViet = new Dictionary[5];
        tuDienAnhViet[0] = d1;
        tuDienAnhViet[1] = new Dictionary<>("Anh 1","Việt 1");
        tuDienAnhViet[2] = new Dictionary<>("Anh 2","Việt 2");
        tuDienAnhViet[3] = new Dictionary<>("Anh 3","Việt 3");
        tuDienAnhViet[4] = new Dictionary<>("Anh 4","Việt 4");
        for (int i=0;i<4;i++){
            System.out.println(tuDienAnhViet[i].toString());
        }
    }
    //VD2
    Dictionary<Integer,Character>[] bangMaAscii = new Dictionary[256];
    bangMaAscii[0] = new Dictionary<>(32," ");
    bangMaAscii[1] = new Dictionary<>(33,"!");

    //VD3
    Dictionary<Character,Integer>[] mangMaAscii2 = new Dictionary[256];
    bangMaAscii2[0] = new Dictionary<>(" ",32);
    mangMaAscii2[1] = new Dictionary<>("!",33);

    //Dictionary<Student,Transcript>
}
