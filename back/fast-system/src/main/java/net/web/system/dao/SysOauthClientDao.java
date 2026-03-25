package net.web.system.dao;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import net.web.framework.common.dao.BaseDao;
import net.web.system.entity.SysOauthClientEntity;
import org.apache.ibatis.annotations.Mapper;

/**
 * 客户端管理
 *
 * @author 
 */
@Mapper
public interface SysOauthClientDao extends BaseDao<SysOauthClientEntity> {

    default SysOauthClientEntity getByClientId(String clientId){
        return this.selectOne(new QueryWrapper<SysOauthClientEntity>().eq("client_id", clientId));
    }
}
