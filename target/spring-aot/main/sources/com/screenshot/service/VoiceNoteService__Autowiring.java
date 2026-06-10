package com.screenshot.service;

import org.springframework.aot.generate.Generated;
import org.springframework.beans.factory.aot.AutowiredFieldValueResolver;
import org.springframework.beans.factory.support.RegisteredBean;

/**
 * Autowiring for {@link VoiceNoteService}.
 */
@Generated
public class VoiceNoteService__Autowiring {
  /**
   * Apply the autowiring.
   */
  public static VoiceNoteService apply(RegisteredBean registeredBean, VoiceNoteService instance) {
    AutowiredFieldValueResolver.forRequiredField("screenshotDir").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("audioDir").resolveAndSet(registeredBean, instance);
    AutowiredFieldValueResolver.forRequiredField("voiceNoteRepository").resolveAndSet(registeredBean, instance);
    return instance;
  }
}
