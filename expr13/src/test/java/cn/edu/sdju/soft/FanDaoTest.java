package cn.edu.sdju.soft;

import cn.edu.sdju.soft.dao.FanDao;
import cn.edu.sdju.soft.pojo.Fan;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Date;

public class FanDaoTest {

    private ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
    private FanDao fanDao = ctx.getBean("fanDao", FanDao.class);

    @Test
    public void testAddFan() {
        Fan fan = new Fan();
        fan.setFanName("赵六");
        fan.setGender("女");
        fan.setEmail("zhaoliu@qq.com");
        fan.setRegDate(new Date());
        fanDao.addFan(fan);
        System.out.println("添加成功");
    }

    @Test
    public void testSubscribe() {
        // 测试关注
        fanDao.subscribe(1, 1);
        System.out.println("关注成功");
    }

    @Test
    public void testTransactionRollback() {
        // 测试事务回滚
        try {
            fanDao.subscribe(2, 2);
        } catch (Exception e) {
            System.out.println("发生异常，事务已回滚: " + e.getMessage());
        }
    }
}