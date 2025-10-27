package com.sky.controller.admin;

import com.sky.constant.JwtClaimsConstant;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.properties.JwtProperties;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import com.sky.utils.JwtUtil;
import com.sky.vo.EmployeeLoginVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 従業員管理
 */
@RestController
@RequestMapping("/admin/employee")
@Slf4j
@Api(tags = "従業員管理関連インターフェース")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private JwtProperties jwtProperties;

    /**
     * ログイン
     *
     * @param employeeLoginDTO
     * @return
     */
    @PostMapping("/login")
    @ApiOperation(value = "従業員ログイン")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO employeeLoginDTO) {
        log.info("従業員ログイン：{}", employeeLoginDTO);

        Employee employee = employeeService.login(employeeLoginDTO);

        //ログイン成功後、jwtトークンを生成
        Map<String, Object> claims = new HashMap<>();
        claims.put(JwtClaimsConstant.EMP_ID, employee.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        EmployeeLoginVO employeeLoginVO = EmployeeLoginVO.builder()
                .id(employee.getId())
                .userName(employee.getUsername())
                .name(employee.getName())
                .token(token)
                .build();

        return Result.success(employeeLoginVO);
    }

    /**
     * ログアウト
     *
     * @return
     */
    @PostMapping("/logout")
    @ApiOperation("従業員ログアウト")
    public Result<String> logout() {
        return Result.success();
    }

    /**
     * 従業員追加
     * @param employeeDTO
     * @return
     */
    @PostMapping
    @ApiOperation("従業員追加")
    public Result save(@RequestBody EmployeeDTO employeeDTO) {
        log.info("従業員追加、従業員データ：{}", employeeDTO);
        employeeService.save(employeeDTO);
        return Result.success();
    }

    /**
     *  従業員ページング検索
     * @param employeePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("従業員ページング検索")
    public Result<PageResult> page(EmployeePageQueryDTO employeePageQueryDTO){
        log.info("従業員ページング検索:{}", employeePageQueryDTO);
        PageResult pageResult = employeeService.pageQuery(employeePageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 従業員有効化・無効化
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation("従業員有効化・無効化")
    public Result startOrStop(@PathVariable Integer status,Long id){
        log.info("従業員有効化・無効化，従業員：{}，状態：{}",id,status);
        employeeService.startOrStop(status,id);
        return Result.success();
    }

    /**
     * idで従業員情報を検索
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("idで従業員情報を検索")
    public Result<Employee> getById(@PathVariable Long id){
        log.info("idで従業員情報を検索：{}",id);
        Employee employee = employeeService.getById(id);
        return Result.success(employee);
    }

    /**
     * 従業員情報編集
     * @param employeeDTO
     * @return
     */
    @PutMapping
    @ApiOperation("従業員情報編集")
    public Result update(@RequestBody EmployeeDTO employeeDTO){
        log.info("従業員情報編集：{}",employeeDTO);
        employeeService.update(employeeDTO);
        return Result.success();
    }
}
