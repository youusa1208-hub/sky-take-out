package com.sky.exception;

/**
 * パスワード変更失敗例外
 */
public class PasswordEditFailedException extends BaseException{

    public PasswordEditFailedException(String msg){
        super(msg);
    }

}
