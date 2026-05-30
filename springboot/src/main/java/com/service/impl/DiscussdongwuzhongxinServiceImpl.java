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


import com.dao.DiscussdongwuzhongxinDao;
import com.entity.DiscussdongwuzhongxinEntity;
import com.service.DiscussdongwuzhongxinService;
import com.entity.vo.DiscussdongwuzhongxinVO;
import com.entity.view.DiscussdongwuzhongxinView;

@Service("discussdongwuzhongxinService")
public class DiscussdongwuzhongxinServiceImpl extends ServiceImpl<DiscussdongwuzhongxinDao, DiscussdongwuzhongxinEntity> implements DiscussdongwuzhongxinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussdongwuzhongxinEntity> page = this.selectPage(
                new Query<DiscussdongwuzhongxinEntity>(params).getPage(),
                new EntityWrapper<DiscussdongwuzhongxinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussdongwuzhongxinEntity> wrapper) {
		  Page<DiscussdongwuzhongxinView> page =new Query<DiscussdongwuzhongxinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussdongwuzhongxinVO> selectListVO(Wrapper<DiscussdongwuzhongxinEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussdongwuzhongxinVO selectVO(Wrapper<DiscussdongwuzhongxinEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussdongwuzhongxinView> selectListView(Wrapper<DiscussdongwuzhongxinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussdongwuzhongxinView selectView(Wrapper<DiscussdongwuzhongxinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
