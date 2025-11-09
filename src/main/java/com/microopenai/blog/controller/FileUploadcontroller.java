package com.microopenai.blog.controller;

import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

@RestController
@Api(tags = "文件上传管理")
public class FileUploadcontroller extends BasicController {

    private String folder = "upload";

    @PostMapping("/upload")
    @ApiOperation("文件上传")
    public ResponseResult<ArrayList<String>> upload(boolean waterMark, MultipartFile[] photos, HttpServletRequest request) {
        System.out.println(waterMark);
        if(waterMark) {
            System.out.println("增加水印");
        } else {
            System.out.println("原生态");
        }
//         String path = request.getServletContext().getRealPath("/" + folder + "/");   // 部署服务器使用路径
//         String path = "D:\\study\\java\\springboot-blog-server\\src\\main\\resources\\static\\" + folder;    // 测试路径
        String path = "G:\\study\\java\\springboot-blog-server\\src\\main\\resources\\static\\" + folder;
        ArrayList<String> fileNmaeList = new ArrayList<>();
        for(MultipartFile photo: photos) {
            try {
                fileNmaeList.add(saveFile(photo, path));
            } catch (IOException e) {
                throw new DatabseException("上传失败");

//                return new ResponseResult<>("上传失败", fileNmaeList);
            }
        }
        return new ResponseResult<>("上传成功", fileNmaeList);
    }
    public String saveFile(MultipartFile photo, String path) throws IOException {
        File dir = new File(path);
        if (!dir.exists()) {
            // 文件路径不存在则创建
            dir.mkdir();
        }
        // File file = new File(path + '/' + photo.getOriginalFilename());
        String fileName = System.currentTimeMillis() + "-" + photo.getOriginalFilename();
        System.out.println("photo.getOriginalFilename()：" + photo.getOriginalFilename());
        File file = new File(path + '/' + fileName);
        photo.transferTo(file);
        return '/' + folder + '/' + fileName;
    }
}
