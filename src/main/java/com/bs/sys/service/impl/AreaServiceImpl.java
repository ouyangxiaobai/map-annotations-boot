package com.bs.sys.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.bs.sys.entity.Area;
import com.bs.sys.entity.Role;
import com.bs.sys.mapper.AreaMapper;
import com.bs.sys.mapper.RoleMapper;
import com.bs.sys.service.AreaService;
import com.bs.sys.service.IRoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * InnoDB free: 9216 kB 服务实现类
 * </p>
 *
 */
@Service
@Transactional
public class AreaServiceImpl extends ServiceImpl<AreaMapper, Area> implements AreaService {

}
