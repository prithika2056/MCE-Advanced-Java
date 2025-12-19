package edu.mce.prithika.mobileshop.interfaces;

import edu.mce.prithika.mobileshop.models.Mobile;
import java.util.List;

public interface MobileCRUD {
    int createMobile(Mobile mobile);
    List<Mobile> readMobiles();
    int updateMobile(Mobile mobile);
    int deleteMobile(long id);
    Mobile readMobile(long id);
}
