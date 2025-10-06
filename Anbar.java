package arraylist;

public class Anbar<T> implements Saxlayici<T> {

    private T mehsul;


    @Override
    public void saxla(T deyer) {
        this.mehsul = deyer;
    }

    @Override
    public T oxu() {
        return mehsul;
    }
}
