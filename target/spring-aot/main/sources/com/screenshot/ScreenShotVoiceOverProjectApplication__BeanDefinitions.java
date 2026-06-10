package com.screenshot;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link ScreenShotVoiceOverProjectApplication}.
 */
@Generated
public class ScreenShotVoiceOverProjectApplication__BeanDefinitions {
  /**
   * Get the bean definition for 'screenShotVoiceOverProjectApplication'.
   */
  public static BeanDefinition getScreenShotVoiceOverProjectApplicationBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(ScreenShotVoiceOverProjectApplication.class);
    beanDefinition.setInstanceSupplier(ScreenShotVoiceOverProjectApplication::new);
    return beanDefinition;
  }
}
