package com.entity.view;

import com.entity.DongwuzhongxinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 动物中心
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-04-03 00:53:45
 */
@TableName("dongwuzhongxin")
public class DongwuzhongxinView  extends DongwuzhongxinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DongwuzhongxinView(){
	}
 
 	public DongwuzhongxinView(DongwuzhongxinEntity dongwuzhongxinEntity){
 	try {
			BeanUtils.copyProperties(this, dongwuzhongxinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
