package com.runleez.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "image")
public class ImageProperties {
    /**
     * 图片存储的绝对路径
     */
    private String absTmpPath;
    
    public String buildImgUrl(String fileName) {
//        return "D:/Java/Project/tmp/image/" + fileName;
        return absTmpPath  + fileName;
    }
}
