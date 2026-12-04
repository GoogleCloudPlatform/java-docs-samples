/*
 * Copyright 2020 Google LLC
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

package functions;

// [START functions_http_form_data]

import com.google.cloud.functions.HttpFunction;
import com.google.cloud.functions.HttpRequest;
import com.google.cloud.functions.HttpResponse;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.logging.Logger;

public class HttpFormData implements HttpFunction {
  private static final Logger logger = Logger.getLogger(HttpFormData.class.getName());

  @Override
  public void service(HttpRequest request, HttpResponse response)
      throws IOException {

    if (!"POST".equals(request.getMethod())) {
      response.setStatusCode(HttpURLConnection.HTTP_BAD_METHOD);
      return;
    }

    // This code will process each file uploaded.
    Path tempDirectory =
        Paths.get(System.getProperty("java.io.tmpdir")).toAbsolutePath().normalize();
    for (HttpRequest.HttpPart httpPart : request.getParts().values()) {
      String filename = httpPart.getFileName().orElse(null);
      if (filename == null) {
        continue;
      }

      // Strip any client-supplied path components to prevent path traversal.
      Path filePath;
      String sanitizedFilename;
      try {
        Path baseName = Paths.get(filename.replace('\\', '/')).getFileName();
        if (baseName == null) {
          response.setStatusCode(HttpURLConnection.HTTP_BAD_REQUEST);
          return;
        }
        sanitizedFilename = baseName.toString();
        filePath = tempDirectory.resolve(sanitizedFilename).normalize();
      } catch (InvalidPathException e) {
        response.setStatusCode(HttpURLConnection.HTTP_BAD_REQUEST);
        return;
      }

      if (!filePath.startsWith(tempDirectory) || filePath.equals(tempDirectory)) {
        response.setStatusCode(HttpURLConnection.HTTP_BAD_REQUEST);
        return;
      }

      logger.info("Processed file: " + sanitizedFilename);

      // Note: GCF's temp directory is an in-memory file system
      // Thus, any files in it must fit in the instance's memory.

      // Note: files saved to a GCF instance itself may not persist across executions.
      // Persistent files should be stored elsewhere, e.g. a Cloud Storage bucket.
      try {
        Files.copy(httpPart.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

        // TODO(developer): process saved files here
      } finally {
        Files.deleteIfExists(filePath);
      }
    }

    // This code will process other form fields.
    request.getQueryParameters().forEach(
        (fieldName, fieldValues) -> {
          String firstFieldValue = fieldValues.get(0);

          // TODO(developer): process field values here
          logger.info(String.format(
              "Processed field: %s (value: %s)", fieldName, firstFieldValue));
        });
  }
}
// [END functions_http_form_data]
