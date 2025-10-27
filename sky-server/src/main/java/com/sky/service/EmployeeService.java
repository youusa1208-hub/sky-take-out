package com.sky.service;

import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.result.PageResult;

public interface EmployeeService {

    /**
     * 従業員ログイン
     * @param employeeLoginDTO
     * @return
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);

    /**
     * 従業員追加
     * @param employeeDTO
     */
    void save(EmployeeDTO employeeDTO);


    /**
     * 従業員ページング検索
     * @param employeePageQueryDTO
     * @return
     */
    PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 従業員ID有効化・無効化
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * idで従業員情報を検索
     * @param id
     * @return
     */
    Employee getById(Long id);

    /**
     * 従業員情報編集
     * @param employeeDTO
     */
    void update(EmployeeDTO employeeDTO);
}
