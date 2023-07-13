package co.egen.somch.lis.service.reportResourceService;

import co.egen.somch.common.enums.registration_service.ReportResourceEnum;
import co.egen.somch.common.utill.DateUtility;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

@Service
public class ReportResourceService {

    private Function<String, InputStream> functionInputStream = this.getClass()::getResourceAsStream;
    private Map<ReportResourceEnum, BufferedImage> cashResource = new HashMap<>();
    private String DEFAULT_PATTERN = "dd/MM/yyyy";

    @PostConstruct
    public void loadAllResource() {
        try {
            cashResource.put(ReportResourceEnum.SOMCH_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/somch_logo.png")));
            cashResource.put(ReportResourceEnum.E_GENERATION_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/eGeneration.png")));
            cashResource.put(ReportResourceEnum.MARS_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/mars.png")));
            cashResource.put(ReportResourceEnum.GOVERNMENT_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/govt-logo.png")));
            cashResource.put(ReportResourceEnum.HOSPITAL_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/hospital-logo.png")));
            cashResource.put(ReportResourceEnum.BCC_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/bcc-logo.png")));
            cashResource.put(ReportResourceEnum.SUST_LOGO, ImageIO.read(functionInputStream.apply("/reports/images/sust-logo.png")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Map<String, Object> getCommonResource() {
        var params = new HashMap<String, Object>();
        params.put("somchLogo", getResource(ReportResourceEnum.SOMCH_LOGO));
        params.put("eGenerationLogo", getResource(ReportResourceEnum.E_GENERATION_LOGO));
        params.put("marsLogo", getResource(ReportResourceEnum.MARS_LOGO));
        return params;
    }

    public BufferedImage getResource(ReportResourceEnum resourceEnum) {
        return cashResource.get(resourceEnum);
    }

    public String getCurrentDateTime() {
        return DateUtility.getStringFromDateTime(LocalDateTime.now(), "dd/MM/yyyy hh:mm a");
    }

    public String formatDate(LocalDate date) {
        if(Objects.isNull(date)) return null;
        return date.format(DateTimeFormatter.ofPattern(DEFAULT_PATTERN)) ;
    }
    public String formatDate(String date) {
        if(Objects.isNull(date)) return null;
        return LocalDate.parse(date).format(DateTimeFormatter.ofPattern(DEFAULT_PATTERN)) ;
    }

    public String formatDate(LocalDateTime var1) {
        if(Objects.isNull(var1)) return null;
        return var1.format(DateTimeFormatter.ofPattern(DEFAULT_PATTERN));
    }

    public String formatDate(String date, String pattern) {
        Objects.requireNonNull(date);
        Objects.requireNonNull(pattern);
        return LocalDate.parse(date).format(DateTimeFormatter.ofPattern(pattern));
    }

    public static <T> T ifNullElse(T obj, T defaultObj) {
        return obj == null ? defaultObj : Objects.requireNonNull(obj);
    }
}
