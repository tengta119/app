package com.lbwxxc.app.service.domain.mapper;

import com.lbwxxc.app.service.domain.dataobject.ClassDO;

public interface ClassDOMapper {

    int deleteByPrimaryKey(Integer id);

    int insert(ClassDO record);

    int insertSelective(ClassDO record);

    ClassDO selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(ClassDO record);

    int updateByPrimaryKey(ClassDO record);
}
