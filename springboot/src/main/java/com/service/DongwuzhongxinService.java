package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DongwuzhongxinEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DongwuzhongxinVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DongwuzhongxinView;


/**
 * 动物中心
 *
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
public interface DongwuzhongxinService extends IService<DongwuzhongxinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DongwuzhongxinVO> selectListVO(Wrapper<DongwuzhongxinEntity> wrapper);
   	
   	DongwuzhongxinVO selectVO(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);
   	
   	List<DongwuzhongxinView> selectListView(Wrapper<DongwuzhongxinEntity> wrapper);
   	
   	DongwuzhongxinView selectView(@Param("ew") Wrapper<DongwuzhongxinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DongwuzhongxinEntity> wrapper);

   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<DongwuzhongxinEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<DongwuzhongxinEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<DongwuzhongxinEntity> wrapper);



}

