package com.screenshot.controller;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link VoiceNoteController}.
 */
@Generated
public class VoiceNoteController__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static VoiceNoteController apply(RegisteredBean registeredBean,
      VoiceNoteController instance) {
    AutowiredFieldValueResolver.forRequiredField("voiceNoteService").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
