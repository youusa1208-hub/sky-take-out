package com.sky.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.constant.PasswordConstant;
import com.sky.constant.StatusConstant;
import com.sky.context.BaseContext;
import com.sky.dto.EmployeeDTO;
import com.sky.dto.EmployeeLoginDTO;
import com.sky.dto.EmployeePageQueryDTO;
import com.sky.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.EmployeeService;
import java.util.List;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private EmployeeService employeeService;

    /**
     * 従業員ログイン
     *
     * @param employeeLoginDTO
     * @return
     */
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        //1、ユーザー名でデータベースのデータを検索
        Employee employee = employeeMapper.getByUsername(username);

        //2、各種例外状況を処理（ユーザー名が存在しない、パスワードが誤っている、アカウントがロックされている）
        if (employee == null) {
            //アカウントが存在しない
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }

        //パスワード比較
        //フロントから送信されたパスワードをMD5で暗号化
        password = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!password.equals(employee.getPassword())) {
            //パスワードが誤り
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }

        if (employee.getStatus() == StatusConstant.DISABLE) {
            //アカウントがロックされている
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }

        //3、エンティティーオブジェクトを返却
        return employee;
    }

    /**
     * 従業員追加
     * @param employeeDTO
     */
    @Override
    public void save(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();

        //オブジェクト属性コピー
        BeanUtils.copyProperties(employeeDTO, employee);

        //アカウント状態を設定、デフォルトは通常状態：1は通常、0は無効
        employee.setStatus(StatusConstant.ENABLE);

        //初期パスワードを設定し、MD5で暗号化
        employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_PASSWORD.getBytes()));

        //現在のレコード作成時間と更新時間を設定、データベースで自動フィル実装
//        employee.setCreateTime(LocalDateTime.now());
//        employee.setUpdateTime(LocalDateTime.now());

        //現在のレコード作成者を設定
//        employee.setCreateUser(BaseContext.getCurrentId());
//        employee.setUpdateUser(BaseContext.getCurrentId());

        //Mapper層を呼び出し、追加操作を実行
        employeeMapper.insert(employee);
    }

    /**
     * 従業員ページング検索
     * @param employeePageQueryDTO
     * @return
     */
    @Override
    public PageResult pageQuery(EmployeePageQueryDTO employeePageQueryDTO) {
        //ージング開始
        PageHelper.startPage(employeePageQueryDTO.getPage(), employeePageQueryDTO.getPageSize());

        Page<Employee> page = employeeMapper.pageQuery(employeePageQueryDTO);

        long total = page.getTotal();
        List<Employee> records = page.getResult();

        return new PageResult(total, records);
    }

    /**
     * 従業員有効化・無効化
     * @param status
     * @param id
     */
    @Override
    public void startOrStop(Integer status, Long id) {
        //idで従業員情報を検索
//        Employee employee = new Employee();
//        employee.setStatus();
//        employee.setId();

        Employee employee = Employee.builder()
                .status(status)
                .id(id)
                .build();

        employeeMapper.update(employee);
        }


    /**
     * idで従業員情報を検索
     * @param id
     * @return
     */
    @Override
    public Employee getById(Long id) {
        Employee employee = employeeMapper.getById(id);
        employee.setPassword("****");
        return employee;
    }

    /**
     * 従業員情報編集
     * @param employeeDTO
     */
    @Override
    public void update(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();

        //オブジェクト属性コピー
        BeanUtils.copyProperties(employeeDTO, employee);

        //現在のレコード更新時間を設定、データベースで自動フィル実装
        employee.setUpdateTime(LocalDateTime.now());

        //現在のレコード更新者を設定
//        employee.setUpdateUser(BaseContext.getCurrentId());
//        employee.setUpdateTime(LocalDateTime.now());

        //Mapper層を呼び出し、編集操作を実行
        employeeMapper.update(employee);

    }


}
