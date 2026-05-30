package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.JiuzhuhuodongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.JiuzhuhuodongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.JiuzhuhuodongView;


/**
 * 救助活动
 *
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
public interface JiuzhuhuodongService extends IService<JiuzhuhuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JiuzhuhuodongVO> selectListVO(Wrapper<JiuzhuhuodongEntity> wrapper);
   	
   	JiuzhuhuodongVO selectVO(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);
   	
   	List<JiuzhuhuodongView> selectListView(Wrapper<JiuzhuhuodongEntity> wrapper);
   	
   	JiuzhuhuodongView selectView(@Param("ew") Wrapper<JiuzhuhuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<JiuzhuhuodongEntity> wrapper);

   	

}

