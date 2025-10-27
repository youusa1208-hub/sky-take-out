package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.result.Result;
import com.sky.utils.AliOssUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

/**
 * 汎用インターフェース
 */
@RestController
@RequestMapping("/admin/common")
@Slf4j
@Api(tags = "汎用インターフェース")
public class CommonController {

    @Autowired
    private AliOssUtil  aliOssUtil;

    /**
     * ファイルアップロード
     * @param file
     * @return
     */
    @PostMapping("/upload")
    @ApiOperation("ファイルアップロード")
    public Result<String> upload(MultipartFile file)  {
        log.info("ファイルアップロード:{}",file.getOriginalFilename());

        //ファイルをOSSストレージ管理に渡す
        try {
            //ファイル名を取得
            String originalFilename = file.getOriginalFilename();
            //ファイル拡張子を取得
            String extension =  originalFilename.substring(originalFilename.lastIndexOf("."));
            //新しいファイル名を構築
            String objectName = UUID.randomUUID().toString() + extension;

            String url = aliOssUtil.upload(file.getBytes(),objectName);
            log.info("ファイルアップロード成功:{}",url);

            return Result.success(url);
        } catch (IOException e) {
            log.error("ファイルアップロード失敗:{}",e);
        }
        return Result.error(MessageConstant.UPLOAD_FAILED);
    }
}
