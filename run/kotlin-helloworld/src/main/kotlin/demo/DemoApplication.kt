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

// [START cloudrun_helloworld_service]
package demo

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Serves a greeting on "/" using the NAME environment variable (defaulting to "World").
 */
@SpringBootApplication
@RestController
class DemoApplication(
  @Value("\${NAME:World}") private val name: String,
) {
  /** Returns a greeting message using the configured NAME environment variable. */
  @GetMapping("/")
  fun index(): String = "Hello $name!"
}

fun main(args: Array<String>) {
  runApplication<DemoApplication>(*args)
}
// [END cloudrun_helloworld_service]
