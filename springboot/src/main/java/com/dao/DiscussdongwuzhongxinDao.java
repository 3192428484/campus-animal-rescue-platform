package com.dao;

import com.entity.DiscussdongwuzhongxinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscussdongwuzhongxinVO;
import com.entity.view.DiscussdongwuzhongxinView;


/**
 * 动物中心评论表
 * 
 * @author 
 * @email 
 * @date 2025-04-03 00:53:46
 */
public interface DiscussdongwuzhongxinDao extends BaseMapper<DiscussdongwuzhongxinEntity> {
	
	List<DiscussdongwuzhongxinVO> selectListVO(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);
	
	DiscussdongwuzhongxinVO selectVO(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);
	
	List<DiscussdongwuzhongxinView> selectListView(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);

	List<DiscussdongwuzhongxinView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);

	
	DiscussdongwuzhongxinView selectView(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);
	

}
