/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.example.flexible.websocket.jettynative;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.Collections;
import org.junit.Before;
import org.junit.Test;

public class ClientSocketTest {
  ClientSocket socket;

  @Before
  public void setUp() {
    socket = new ClientSocket();
  }

  @Test
  public void testOnMessage() {
    assertEquals(ClientSocket.getReceivedMessages().size(), 0);
    socket.onMessage("test");
    assertEquals(ClientSocket.getReceivedMessages().size(), 1);
  }

  @Test
  public void testEscapeHtml() {
    assertEquals("plain text", ClientSocket.escapeHtml("plain text"));
    assertEquals(
        "&lt;img src=x onerror=&quot;alert(&#39;1&#39;)&quot;&gt;&amp;",
        ClientSocket.escapeHtml("<img src=x onerror=\"alert('1')\">&"));
    assertEquals(
        "[alpha, &lt;b&gt;beta&lt;/b&gt;]",
        ClientSocket.escapeHtml(Arrays.asList("alpha", "<b>beta</b>")));
    assertEquals("[]", ClientSocket.escapeHtml(Collections.emptyList()));
    assertEquals("null", ClientSocket.escapeHtml(null));
    assertEquals("&amp;lt;", ClientSocket.escapeHtml("&lt;"));
  }
}
