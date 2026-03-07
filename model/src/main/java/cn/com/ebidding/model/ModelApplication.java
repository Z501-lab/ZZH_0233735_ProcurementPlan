package cn.com.ebidding.model;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ⚠️ 临时启动类：仅用于测试 Model 模块配置，测试完成后请立即删除！
 */
@SpringBootApplication
// ✅ 显式指定 Mapper 扫描路径，确保能找到 XML 和接口
@MapperScan("cn.com.ebidding.model.**.mapper")
public class ModelApplication {
    public static void main(String[] args) {
        SpringApplication.run(ModelApplication.class, args);
        System.out.println("✅ Model 模块临时启动成功！可以进行测试了。");
    }
}