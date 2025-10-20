package cn.j3code.config.vo.query;

import cn.j3code.config.exception.SysException;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * @author J3
 * @package cn.j3code.config.vo
 * @createTime 2023/7/13 - 16:15
 * @description 公共分页查询属性
 */
@Data
public class QueryPage {
    private Long size = 10L;
    private Long current = 1L;
    /**
     * 需要进行排序的字段
     */
    private String column;
    /**
     * 自然排序(正序)：由小到大，asc，“-” 号开头：true
     * 倒序：由大到小，desc，“+”号开头：false
     */
    private boolean asc = true;

    public void setColumn(String column) {
        if (StringUtils.isBlank(column)) {
            return;
        }
        if (column.startsWith("+")) {
            this.asc = false;
        }
        this.column = column.substring(1);
    }

    public void setSize(Long size) {
        if (size > 50) {
            throw new SysException("每页最大显示条目为 50！");
        }
        this.size = size;
    }
}
