package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DongwuzhongxinDao;
import com.entity.DongwuzhongxinEntity;
import com.service.DongwuzhongxinService;
import com.entity.vo.DongwuzhongxinVO;
import com.entity.view.DongwuzhongxinView;

@Service("dongwuzhongxinService")
public class DongwuzhongxinServiceImpl extends ServiceImpl<DongwuzhongxinDao, DongwuzhongxinEntity> implements DongwuzhongxinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DongwuzhongxinEntity> page = this.selectPage(
                new Query<DongwuzhongxinEntity>(params).getPage(),
                new EntityWrapper<DongwuzhongxinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DongwuzhongxinEntity> wrapper) {
		  Page<DongwuzhongxinView> page =new Query<DongwuzhongxinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DongwuzhongxinVO> selectListVO(Wrapper<DongwuzhongxinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DongwuzhongxinVO selectVO(Wrapper<DongwuzhongxinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DongwuzhongxinView> selectListView(Wrapper<DongwuzhongxinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DongwuzhongxinView selectView(Wrapper<DongwuzhongxinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<DongwuzhongxinEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<DongwuzhongxinEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<DongwuzhongxinEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
