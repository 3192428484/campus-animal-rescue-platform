package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussjiuzhuhuodongEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussjiuzhuhuodongVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussjiuzhuhuodongView;


/**
 * 救助活动评论表
 *
 * @author 
 * @email 
 * @date 2025-04-03 00:53:46
 */
public interface DiscussjiuzhuhuodongService extends IService<DiscussjiuzhuhuodongEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussjiuzhuhuodongVO> selectListVO(Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
   	
   	DiscussjiuzhuhuodongVO selectVO(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
   	
   	List<DiscussjiuzhuhuodongView> selectListView(Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
   	
   	DiscussjiuzhuhuodongView selectView(@Param("ew") Wrapper<DiscussjiuzhuhuodongEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussjiuzhuhuodongEntity> wrapper);

   	

}

