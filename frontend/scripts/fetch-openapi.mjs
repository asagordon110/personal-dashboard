// Fetches the backend's generated OpenAPI spec so ng-openapi-gen can build
// the Angular API client from it. Requires the backend to be running
// (./mvnw spring-boot:run) on 127.0.0.1:8080.
import { writeFile } from "node:fs/promises";

const url = "http://127.0.0.1:8080/v3/api-docs";
const response = await fetch(url);
if (!response.ok) {
  throw new Error(`Failed to fetch ${url}: ${response.status} ${response.statusText}`);
}
const spec = await response.text();
await writeFile(new URL("../openapi.json", import.meta.url), spec);
console.log("Wrote openapi.json from", url);
