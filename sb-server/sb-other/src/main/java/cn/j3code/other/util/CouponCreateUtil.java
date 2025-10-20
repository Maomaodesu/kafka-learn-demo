package cn.j3code.other.util;

import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * @author J3
 * @package cn.j3code.other.util
 * @createTime 2023/9/8 - 17:43
 * @description 优惠券生成工具
 * 此工具只适用于下面模板：
 * https://small-boss-1300362712.cos.ap-guangzhou.myqcloud.com/1/2023-09-08/ztqcopxb78223775929479168.png
 */
@Slf4j
public class CouponCreateUtil {
    public static void main(String[] args) {

        CouponCreateUtil.FillData fillData = new CouponCreateUtil.FillData();
        fillData.setMerchantName("三哥码店");
        fillData.setMerchantAvatarUrl("https://profile-avatar.csdnimg.cn/0eaeeb8e701248448cb612c91bd0f786_mxt51220.jpg");
        fillData.setCommodityName("J3code");
        fillData.setMoney("100");
        fillData.setEndTime("2023/09/16 12:00");
        fillData.setAcquireUrl("https://j3code.cn");

        try {
            ImageIO.write(CouponCreateUtil.createCoupon(fillData), "png", new File("E:\\MyWork\\我的文档\\Docs\\2，随笔\\项目\\4、small-boss\\项目文档\\20、优惠卷\\img\\模板2.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static BufferedImage createCoupon(FillData fillData) {
        try {
            // 加载模板图片
            BufferedImage template = ImageIO.read(new URL("https://small-boss-1300362712.cos.ap-guangzhou.myqcloud.com/1/2023-09-08/ztqcopxb78223775929479168.png"));

            // 根据模板图片的尺寸创建一个新的 BufferedImage 对象
            int width = template.getWidth();
            int height = template.getHeight();
            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            // 创建 Graphics2D 对象
            Graphics2D g = image.createGraphics();

            //消除画图锯齿
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // 在新图片上绘制模板图片
            g.drawImage(template, 0, 0, null);

            // 店铺名称
            g.setFont(new Font("微软雅黑", Font.PLAIN, 25));
            g.setColor(Color.BLACK);
            g.drawString(fillData.getMerchantName(), 105, 50);

            // 商品名称
            g.setFont(new Font("微软雅黑", Font.PLAIN, 52));
            g.setColor(Color.BLACK);
            FontMetrics fm = g.getFontMetrics();
            Rectangle2D stringBounds = fm.getStringBounds(fillData.getCommodityName(), g);
            g.drawString(fillData.getCommodityName(), (template.getWidth() - (int) stringBounds.getWidth()) / 2, 222);

            // 优惠价格
            g.setFont(new Font("微软雅黑", Font.PLAIN, 75));
            g.setColor(Color.BLACK);
            g.drawString(fillData.getMoney(), 75, 435);

            // 过期时间
            g.setFont(new Font("微软雅黑", Font.PLAIN, 30));
            g.setColor(Color.BLACK);
            g.drawString(fillData.getEndTime(), 224, 447);


            // 店铺头像
            BufferedImage content = convertCircular(ImageIO.read(new URL(fillData.getMerchantAvatarUrl())));
            g.drawImage(content.getScaledInstance(63, 63, Image.SCALE_DEFAULT), 26, 16, null);

            // 二维码（内容为一个链接）
            QrConfig config = new QrConfig(136, 136);
            // 高纠错级别
            config.setErrorCorrection(ErrorCorrectionLevel.H);
            config.setImg(ImageIO.read(new URL("https://small-boss-1300362712.cos.ap-guangzhou.myqcloud.com/1/2023-08-25/ehyhy2uq73052850728742912.jpg")));
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            QrCodeUtil.generate(fillData.getAcquireUrl(), config, "png", outputStream);
            BufferedImage qrCodeImage = ImageIO.read(new ByteArrayInputStream(outputStream.toByteArray()));
            g.drawImage(qrCodeImage.getScaledInstance(136, 136, Image.SCALE_DEFAULT), 440, 600, null);

            g.dispose();

            // 返回合成后的图片
            return image;
        } catch (IOException e) {
            log.error("创建优惠券出错：", e);
            throw new RuntimeException("创建优惠券出错!");
        }
    }

    /**
     * 传入的图像必须是正方形的 才会 圆形 如果是长方形的比例则会变成椭圆的
     * <p>
     * 用户头像地址
     *
     * @return
     * @throws IOException
     */
    private static BufferedImage convertCircular(BufferedImage bi1) throws IOException {
        BufferedImage formatAvatarImage = new BufferedImage(bi1.getWidth() + 10, bi1.getHeight() + 10, BufferedImage.TYPE_4BYTE_ABGR);
        Graphics2D graphics = formatAvatarImage.createGraphics();

        BufferedImage bi2 = new BufferedImage(bi1.getWidth(), bi1.getHeight(), BufferedImage.TYPE_4BYTE_ABGR);
        Ellipse2D.Double shape = new Ellipse2D.Double(0, 0, bi1.getWidth(), bi1.getHeight());
        Graphics2D g2 = bi2.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setClip(shape);
        // 使用 setRenderingHint 设置抗锯齿
        g2.drawImage(bi1, 0, 0, null);
        // 设置颜色
        g2.setBackground(Color.green);
        g2.dispose();

        int border = 3;
        //画笔是4.5个像素，BasicStroke的使用可以查看下面的参考文档
        //使画笔时基本会像外延伸一定像素，具体可以自己使用的时候测试
        Stroke s = new BasicStroke(4.5F, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
        graphics.setStroke(s);
        graphics.setColor(Color.WHITE);
        graphics.drawOval(border, border, (bi1.getWidth() + 10) - border * 2, (bi1.getWidth() + 10) - border * 2);
        graphics.dispose();

        return bi2;
    }

    @Data
    public static class FillData {
        /**
         * 商户头像
         */
        private String merchantAvatarUrl;
        /**
         * 商户名称
         */
        private String merchantName;
        /**
         * 商品名称
         */
        private String commodityName;
        /**
         * 优惠金额
         */
        private String money;
        /**
         * 结束时间，格式
         * 2023/09/16 12:00
         */
        private String endTime;

        /**
         * 优惠券领取地址
         */
        private String acquireUrl;
    }
}
