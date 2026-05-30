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


import com.dao.JiuzhuhuodongDao;
import com.entity.JiuzhuhuodongEntity;
import com.service.JiuzhuhuodongService;
import com.entity.vo.JiuzhuhuodongVO;
import com.entity.view.JiuzhuhuodongView;

@Service("jiuzhuhuodongService")
public class JiuzhuhuodongServiceImpl extends ServiceImpl<JiuzhuhuodongDao, JiuzhuhuodongEntity> implements JiuzhuhuodongService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<JiuzhuhuodongEntity> page = this.selectPage(
                new Query<JiuzhuhuodongEntity>(params).getPage(),
                new EntityWrapper<JiuzhuhuodongEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<JiuzhuhuodongEntity> wrapper) {
		  Page<JiuzhuhuodongView> page =new Query<JiuzhuhuodongView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<JiuzhuhuodongVO> selectListVO(Wrapper<JiuzhuhuodongEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public JiuzhuhuodongVO selectVO(Wrapper<JiuzhuhuodongEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<JiuzhuhuodongView> selectListView(Wrapper<JiuzhuhuodongEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public JiuzhuhuodongView selectView(Wrapper<JiuzhuhuodongEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
