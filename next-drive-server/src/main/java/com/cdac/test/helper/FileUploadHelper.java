/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cdac.test.helper;

import java.io.FileOutputStream;
import java.io.InputStream;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author hcdc
 */
@Component
public class FileUploadHelper {
        public final String upload_dir = "C:\\Users\\hcdc\\Documents\\NetBeansProjects\\test\\src\\main\\resources\\static\\uploads";
        
        public boolean uploadFile(MultipartFile file)
        {
            boolean f = false;
            try {
                
            InputStream is = file.getInputStream();
            byte data[] = new byte[is.available()];
                is.read(data);
                
                //write 
                FileOutputStream fos = new FileOutputStream(upload_dir+"\\"+file.getOriginalFilename());
                fos.write(data);
                fos.flush();
                fos.close();
                f=true;
            } catch (Exception e) {
            }
            return f;
        }
}
