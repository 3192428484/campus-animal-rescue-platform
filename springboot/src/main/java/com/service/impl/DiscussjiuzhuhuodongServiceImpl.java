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


import com.dao.DiscussjiuzhuhuodongDao;
import com.entity.DiscussjiuzhuhuodongEntity;
import com.service.DiscussjiuzhuhuodongService;
import com.entity.vo.DiscussjiuzhuhuodongVO;
import com.entity.view.DiscussjiuzhuhuodongView;

@Service("discussjiuzhuhuodongService")
public class DiscussjiuzhuhuodongServiceImpl extends ServiceImpl<DiscussjiuzhuhuodongDao, DiscussjiuzhuhuodongEntity> implements DiscussjiuzhuhuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussjiuzhuhuodongEntity> page = this.selectPage(
                new Query<DiscussjiuzhuhuodongEntity>(params).getPage(),
                new EntityWrapper<DiscussjiuzhuhuodongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussjiuzhuhuodongEntity> wrapper) {
		  Page<DiscussjiuzhuhuodongView> page =new Query<DiscussjiuzhuhuodongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DiscussjiuzhuhuodongVO> selectListVO(Wrapper<DiscussjiuzhuhuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscussjiuzhuhuodongVO selectVO(Wrapper<DiscussjiuzhuhuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscussjiuzhuhuodongView> selectListView(Wrapper<DiscussjiuzhuhuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussjiuzhuhuodongView selectView(Wrapper<DiscussjiuzhuhuodongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
