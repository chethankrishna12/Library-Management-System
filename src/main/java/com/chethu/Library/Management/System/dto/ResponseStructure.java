package com.chethu.Library.Management.System.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseStructure<T> {
	private Integer status;
	private String message;
	private T data;
}
