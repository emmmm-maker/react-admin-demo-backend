package com.example.admin.config;

import com.example.admin.ticket.Ticket;
import com.example.admin.ticket.TicketCategory;
import com.example.admin.ticket.TicketPriority;
import com.example.admin.ticket.TicketRepository;
import com.example.admin.ticket.TicketStatus;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedTickets(TicketRepository repository) {
        return args -> {
            if (repository.count() > 0) {
                return;
            }
            repository.saveAll(List.of(
                    new Ticket("导出报表时提示超时", "运营同学导出本月订单报表，等待超过 30 秒后页面报错。", TicketCategory.TECHNICAL, TicketPriority.HIGH, TicketStatus.IN_PROGRESS, "林晓晓", "陈默"),
                    new Ticket("申请新增华东区域筛选项", "希望在数据看板中增加华东区域的快捷筛选。", TicketCategory.PRODUCT, TicketPriority.MEDIUM, TicketStatus.TODO, "赵一鸣", "王璇"),
                    new Ticket("无法重置登录密码", "用户收不到重置密码邮件，邮箱地址已经确认无误。", TicketCategory.ACCOUNT, TicketPriority.URGENT, TicketStatus.TODO, "周宁", "陈默"),
                    new Ticket("活动优惠券核销异常", "订单使用优惠券后金额计算与后台记录不一致。", TicketCategory.OPERATION, TicketPriority.HIGH, TicketStatus.RESOLVED, "张可", "许安"),
                    new Ticket("移动端列表加载偏慢", "低网络环境下首屏加载时间超过 5 秒。", TicketCategory.TECHNICAL, TicketPriority.MEDIUM, TicketStatus.IN_PROGRESS, "何苗", "王璇"),
                    new Ticket("新增客服角色权限", "为外包客服开放工单查看和备注权限。", TicketCategory.PRODUCT, TicketPriority.LOW, TicketStatus.CLOSED, "吴桐", "许安"),
                    new Ticket("客户名称显示乱码", "部分历史客户名称在导入后出现乱码。", TicketCategory.DATA, TicketPriority.HIGH, TicketStatus.TODO, "沈哲", "陈默"),
                    new Ticket("配置中心保存失败", "修改通知策略后点击保存没有成功提示。", TicketCategory.TECHNICAL, TicketPriority.MEDIUM, TicketStatus.RESOLVED, "苏婉", "王璇")
            ));
        };
    }
}
