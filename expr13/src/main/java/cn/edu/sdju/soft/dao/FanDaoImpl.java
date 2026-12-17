package cn.edu.sdju.soft.dao;

import cn.edu.sdju.soft.pojo.Fan;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public class FanDaoImpl implements FanDao {

    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public boolean addFan(Fan fan) {
        String sql = "INSERT INTO tb_fans(fan_name, gender, email, reg_date) VALUES(?,?,?,?)";
        Object[] args = {fan.getFanName(), fan.getGender(), fan.getEmail(), fan.getRegDate()};
        return jdbcTemplate.update(sql, args) > 0;
    }

    @Override
    public boolean deleteFanById(Integer fanId) {
        String sql = "DELETE FROM tb_fans WHERE fan_id = ?";
        return jdbcTemplate.update(sql, fanId) > 0;
    }

    @Override
    public boolean updateFan(Fan fan) {
        String sql = "UPDATE tb_fans SET fan_name=?, gender=?, email=?, reg_date=? WHERE fan_id=?";
        Object[] args = {fan.getFanName(), fan.getGender(), fan.getEmail(),
                fan.getRegDate(), fan.getFanId()};
        return jdbcTemplate.update(sql, args) > 0;
    }

    @Override
    public Fan findFanById(Integer fanId) {
        String sql = "SELECT fan_id AS fanId, fan_name AS fanName, gender, email, reg_date AS regDate " +
                "FROM tb_fans WHERE fan_id = ?";
        RowMapper<Fan> rowMapper = new BeanPropertyRowMapper<>(Fan.class);
        List<Fan> list = jdbcTemplate.query(sql, rowMapper, fanId);
        return list.isEmpty() ? null : list.get(0);
    }

    @Override
    public List<Fan> findAllFans() {
        String sql = "SELECT fan_id AS fanId, fan_name AS fanName, gender, email, reg_date AS regDate " +
                "FROM tb_fans";
        RowMapper<Fan> rowMapper = new BeanPropertyRowMapper<>(Fan.class);
        return jdbcTemplate.query(sql, rowMapper);
    }

    /**
     * 关注公众号
     */
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT,
//            readOnly = false, rollbackFor = Exception.class)
    @Override
    public void subscribe(Integer fanId, Integer publicId) {
        // 1. 粉丝关注列表增加
        String sql1 = "INSERT INTO tb_fan_subscriptions(fan_id, public_id) VALUES(?,?)";
        jdbcTemplate.update(sql1, fanId, publicId);

//        测试事务专用(放开注释)
//        if (true) throw new RuntimeException("测试异常，验证事务是否回滚");

        // 2. 公众号粉丝列表增加
        String sql2 = "INSERT INTO tb_public_fans(public_id, fan_id, is_subscribed) VALUES(?,?,1)";
        jdbcTemplate.update(sql2, publicId, fanId);
    }

    /**
     * 取消关注公众号
     */
//    @Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT,
//            readOnly = false, rollbackFor = Exception.class)
    @Override
    public void unsubscribe(Integer fanId, Integer publicId) {
        String sql1 = "DELETE FROM tb_fan_subscriptions WHERE fan_id=? AND public_id=?";
        jdbcTemplate.update(sql1, fanId, publicId);

        String sql2 = "DELETE FROM tb_public_fans WHERE fan_id=? AND public_id=?";
        jdbcTemplate.update(sql2, fanId, publicId);
    }
}