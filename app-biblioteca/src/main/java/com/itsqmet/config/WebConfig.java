package com.itsqmet.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.format.datetime.DateFormatter;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

  @Override
  public void addResourceHandlers(ResourceHandlerRegistry registry) {
    registry.addResourceHandler("/css/**")
      .addResourceLocations("classpath:/static/css/")
      .setCachePeriod(3600);

    registry.addResourceHandler("/js/**")
      .addResourceLocations("classpath:/static/js/")
      .setCachePeriod(3600);

    registry.addResourceHandler("/img/**")
      .addResourceLocations("classpath:/static/img/")
      .setCachePeriod(3600);

    registry.addResourceHandler("/webjars/**")
      .addResourceLocations("classpath:/META-INF/resources/webjars/")
      .setCachePeriod(3600);
  }

  @Override
  public void addFormatters(FormatterRegistry registry) {
    registry.addFormatter(new DateFormatter("yyyy-MM-dd"));
  }

  @Override
  public void addViewControllers(ViewControllerRegistry registry) {
    // ✅ CORRECTO: Usa "pages/index" porque index.html está en pages/
    registry.addViewController("/").setViewName("pages/index");
    registry.addViewController("/home").setViewName("pages/index");
  }
}
