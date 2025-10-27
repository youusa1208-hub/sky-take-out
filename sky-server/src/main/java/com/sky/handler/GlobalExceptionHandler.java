package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;

/**
 * グローバル例外ハンドラー。プロジェクトでスローされたビジネス例外を処理
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 例外をキャッチ
     * @param ex
     * @return
     */
    @ExceptionHandler
    public Result exceptionHandler(BaseException ex){
        log.error("例外情報：{}", ex.getMessage());
        return Result.error(ex.getMessage());
    }

    /**
     * SQL一意制約例外をキャッチ
     * @param ex
     * @return
     */
    public Result exceptionHandler(SQLIntegrityConstraintViolationException ex){
        //Duplicate entry 'xxx' for key 'idx_username'
        String message = ex.getMessage();
        if (message.contains("Duplicate entry")){
            String[] split = message.split(" ");
            String msg = split[2] + MessageConstant.ALREADY_EXISTS;
            log.error("例外情報：{}", msg);
            return Result.error(msg);
        } else {
            log.error("例外情報：{}", message);
            return Result.error(MessageConstant.UNKNOWN_ERROR);
        }

    }
}
