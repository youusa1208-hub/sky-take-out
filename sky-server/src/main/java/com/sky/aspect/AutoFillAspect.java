package com.sky.aspect;

import com.sky.annotation.AutoFill;
import com.sky.constant.AutoFillConstant;
import com.sky.context.BaseContext;
import com.sky.enumeration.OperationType;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.LocalDateTime;

/**
 * 自動フィールド埋め込み処理用のカスタムアスペクト
 */
@Aspect
@Component
@Slf4j
public class AutoFillAspect {

    /**
     * 切入点
     */

    @Pointcut("execution( * com.sky.mapper.*.*(..)) && @annotation(com.sky.annotation.AutoFill)")
    public void autoFillPointCut() {}

    /**
     * 前置通知。通知内で共通フィールドの自動埋め込みを実施
     */
    @Before("autoFillPointCut()")
    public void autoFill(JoinPoint joinPoint) {
        log.info("動フィールド埋め込み中..");
        // 現在インターセプトされているメソッドのデータベース操作タイプを取得
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();//メソッドのシグネチャを取得
        AutoFill autoFill = signature.getMethod().getAnnotation(AutoFill.class);//メソッドのアノテーションを取得
        OperationType operationType = autoFill.value();//アノテーション内の操作タイプを取得

        //現在インターセプトされているメソッドの引数（エンティティオブジェクト）を取得
        Object[] args = joinPoint.getArgs();
        if (args == null || args.length == 0) {
            return;
        }

        Object entity = args[0];

        //値を設定するデータを準備
        LocalDateTime now = LocalDateTime.now();
        Long currentUserId = BaseContext.getCurrentId();

        //現在の操作タイプを判定し、リフレクションを使用してオブジェクトのプロパティに値を設定
        if (operationType == OperationType.INSERT) {
            //4つの共通フィールドに値を設定
            try {
                Method setCreateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_TIME, LocalDateTime.class);
                Method setCreateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_CREATE_USER, Long.class);
                Method setUpdateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setUpdateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);

                //リフレクションを使用してオブジェクトのプロパティに値を設定
                setCreateTime.invoke(entity, now);
                setCreateUser.invoke(entity, currentUserId);
                setUpdateTime.invoke(entity, now);
                setUpdateUser.invoke(entity, currentUserId);
            }catch (Exception e){
                e.printStackTrace();
            }

        }else if (operationType == OperationType.UPDATE) {
            //2つの共通フィールドに値を設定
            try {
                Method setUpdateTime = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_TIME, LocalDateTime.class);
                Method setUpdateUser = entity.getClass().getDeclaredMethod(AutoFillConstant.SET_UPDATE_USER, Long.class);

                //リフレクションを使用してオブジェクトのプロパティに値を設定
                setUpdateTime.invoke(entity, now);
                setUpdateUser.invoke(entity, currentUserId);
            }catch (Exception e){
                e.printStackTrace();
            }

        }

    }
}

