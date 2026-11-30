/*
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 */

package io.kestros.commons.uilibraries.core.healthchecks;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import io.kestros.commons.uilibraries.api.services.UiLibraryMinificationService;
import org.apache.felix.hc.api.HealthCheck;
import org.apache.felix.hc.api.Result;
import org.apache.sling.testing.mock.sling.junit.SlingContext;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Rule;
import org.junit.Test;

public class UiLibraryMinificationServiceHealthCheckTest {

  private static final String HC_FILTER
      = "(hc.name=UI Library Minification Service Health Check)";

  @Rule
  public SlingContext context = new SlingContext();

  private UiLibraryMinificationServiceHealthCheck healthCheck;

  private UiLibraryMinificationService service;

  @Before
  public void setUp() throws Exception {
    service = mock(UiLibraryMinificationService.class);
    when(service.getDisplayName()).thenReturn("UI Library Minification Service");
    healthCheck = new UiLibraryMinificationServiceHealthCheck();
  }

  @Test
  public void testIsRegisteredHealthCheckAndOkWhenServiceIsBound() {
    context.registerService(UiLibraryMinificationService.class, service);
    context.registerInjectActivateService(healthCheck);

    HealthCheck[] registered = context.getServices(HealthCheck.class, HC_FILTER);
    assertEquals(1, registered.length);
    assertSame(healthCheck, registered[0]);
    assertSame(service, healthCheck.getManagedService());
    assertEquals(Result.Status.OK, healthCheck.execute().getStatus());
  }

  @Test
  public void testIsRegisteredHealthCheckAndCriticalWhenServiceIsNotBound() {
    context.registerInjectActivateService(healthCheck);

    assertEquals(1, context.getServices(HealthCheck.class, HC_FILTER).length);
    assertNull(healthCheck.getManagedService());
    assertEquals(Result.Status.CRITICAL, healthCheck.execute().getStatus());
  }

  @Test
  public void testGetCacheService() {
    assertNull( healthCheck.getManagedService());
  }

  @Test
  public void testGetServiceName() {
    assertEquals("UI Library Minification Service", healthCheck.getServiceName());
  }
}