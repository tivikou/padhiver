package padhiver;
import java.util.HashMap;

public abstract class SortFactory {

    public  abstract BasicSortFactory createSortFactory();

    public  abstract HashMap <String,Sort> createSort();

}