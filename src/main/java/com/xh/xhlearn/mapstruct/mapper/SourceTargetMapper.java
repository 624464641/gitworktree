package com.xh.xhlearn.mapstruct.mapper;

import com.xh.xhlearn.mapstruct.Sources;
import com.xh.xhlearn.mapstruct.Target;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface SourceTargetMapper {
    @Mapping(source = "name", target = "name")
    @Mapping(source = "age", target = "age")
    Target sourceToTarget(Sources source);
}
