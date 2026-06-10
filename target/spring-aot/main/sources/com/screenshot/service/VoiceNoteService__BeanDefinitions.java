package com.screenshot.service;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link VoiceNoteService}.
 */
@Generated
public class VoiceNoteService__BeanDefinitions {
  /**
   * Get the bean definition for 'voiceNoteService'.
   */
  public static BeanDefinition getVoiceNoteServiceBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(VoiceNoteService.class);
    beanDefinition.setInitMethodNames("debugPaths");
    InstanceSupplier<VoiceNoteService> instanceSupplier = InstanceSupplier.using(VoiceNoteService::new);
    instanceSupplier = instanceSupplier.andThen(VoiceNoteService__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
