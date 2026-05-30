package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscussdongwuzhongxinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscussdongwuzhongxinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscussdongwuzhongxinView;


/**
 * 动物中心评论表
 *
 * @author 
 * @email 
 * @date 2025-04-03 00:53:46
 */
public interface DiscussdongwuzhongxinService extends IService<DiscussdongwuzhongxinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussdongwuzhongxinVO> selectListVO(Wrapper<DiscussdongwuzhongxinEntity> wrapper);
   	
   	DiscussdongwuzhongxinVO selectVO(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);
   	
   	List<DiscussdongwuzhongxinView> selectListView(Wrapper<DiscussdongwuzhongxinEntity> wrapper);
   	
   	DiscussdongwuzhongxinView selectView(@Param("ew") Wrapper<DiscussdongwuzhongxinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussdongwuzhongxinEntity> wrapper);

   	

}

