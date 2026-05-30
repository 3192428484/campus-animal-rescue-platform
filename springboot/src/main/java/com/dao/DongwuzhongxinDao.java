package com.dao;

import com.entity.DongwuzhongxinEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DongwuzhongxinVO;
import com.entity.view.DongwuzhongxinView;


/**
 * 动物中心
 * 
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
public interface DongwuzhongxinDao extends BaseMapper<DongwuzhongxinEntity> {
	
	List<DongwuzhongxinVO> selectListVO(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);
	
	DongwuzhongxinVO selectVO(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);
	
	List<DongwuzhongxinView> selectListView(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);

	List<DongwuzhongxinView> selectListView(Pagination page,@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);

	
	DongwuzhongxinView selectView(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);



}
