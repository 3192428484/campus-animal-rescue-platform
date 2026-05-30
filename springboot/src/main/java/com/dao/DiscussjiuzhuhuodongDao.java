package com.dao;

import com.entity.DiscussjiuzhuhuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussjiuzhuhuodongVO;
import com.entity.view.DiscussjiuzhuhuodongView;


/**
 * 救助活动评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-03 00:53:46
 */
public interface DiscussjiuzhuhuodongDao extends BaseMapper<DiscussjiuzhuhuodongEntity> {
	
	List<DiscussjiuzhuhuodongVO> selectListVO(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
	
	DiscussjiuzhuhuodongVO selectVO(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
	
	List<DiscussjiuzhuhuodongView> selectListView(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);

	List<DiscussjiuzhuhuodongView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);

	
	DiscussjiuzhuhuodongView selectView(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
	

}
