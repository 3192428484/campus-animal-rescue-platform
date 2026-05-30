package com.dao;

import com.entity.JiuzhuhuodongEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.JiuzhuhuodongVO;
import com.entity.view.JiuzhuhuodongView;


/**
 * 救助活动
 * 
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
public interface JiuzhuhuodongDao extends BaseMapper<JiuzhuhuodongEntity> {
	
	List<JiuzhuhuodongVO> selectListVO(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);
	
	JiuzhuhuodongVO selectVO(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);
	
	List<JiuzhuhuodongView> selectListView(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);

	List<JiuzhuhuodongView> selectListView(Pagination page,@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);

	
	JiuzhuhuodongView selectView(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);
	

}
