package cn.edu.sdju.soft.dao;

import cn.edu.sdju.soft.pojo.Fan;
import java.util.List;

public interface FanDao {
    boolean addFan(Fan fan);
    boolean deleteFanById(Integer fanId);
    boolean updateFan(Fan fan);
    Fan findFanById(Integer fanId);
    List<Fan> findAllFans();

    // 粉丝关注
    void subscribe(Integer fanId, Integer publicId);

    //取消关注
    void unsubscribe(Integer fanId, Integer publicId);
}