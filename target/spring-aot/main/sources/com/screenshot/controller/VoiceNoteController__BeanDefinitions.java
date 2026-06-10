package com.screenshot.controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.support.InstanceSupplier;
import org.springframework.beans.factory.support.RootBeanDefinition;

/**
 * Bean definitions for {@link VoiceNoteController}.
 */
@Generated
public class VoiceNoteController__BeanDefinitions {
  /**
   * Get the bean definition for 'voiceNoteController'.
   */
  public static BeanDefinition getVoiceNoteControllerBeanDefinition() {
    RootBeanDefinition beanDefinition = new RootBeanDefinition(VoiceNoteController.class);
    InstanceSupplier<VoiceNoteController> instanceSupplier = InstanceSupplier.using(VoiceNoteController::new);
    instanceSupplier = instanceSupplier.andThen(VoiceNoteController__Autowiring::apply);
    beanDefinition.setInstanceSupplier(instanceSupplier);
    return beanDefinition;
  }
}
