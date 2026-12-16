/*
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package demo

import com.google.common.truth.Truth.assertThat
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient
import org.springframework.test.web.reactive.server.WebTestClient

@SpringBootTest(
  classes = [DemoApplication::class],
  webEnvironment = WebEnvironment.RANDOM_PORT,
  properties = ["NAME=Cloud Run"],
)
@AutoConfigureWebTestClient
class DemoApplicationTest {

  @Autowired
  private lateinit var webTestClient: WebTestClient

  @Test
  fun index_returnsGreetingWithConfiguredName() {
    val body =
      webTestClient
        .get()
        .uri("/")
        .exchange()
        .expectStatus()
        .isOk
        .expectBody(String::class.java)
        .returnResult()
        .responseBody

    assertThat(body).isEqualTo("Hello Cloud Run!")
  }

  @Test
  fun index_returnsDefaultGreetingWhenDirectInvoked() {
    val app = DemoApplication("World")
    assertThat(app.index()).isEqualTo("Hello World!")
  }
}
