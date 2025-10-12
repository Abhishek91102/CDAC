package com.codearena.backend.serviceImpl;


import com.codearena.backend.dto.CodeExecutionDTO;
import com.codearena.backend.service.CodeExecutionService;



import org.json.JSONArray;                // Used to build JSON array for payload
import org.json.JSONObject;               // Used to build JSON objects for payload
import kong.unirest.HttpResponse;         // Used to handle HTTP response
import kong.unirest.JsonNode;             // Used to read JSON body from response
import kong.unirest.Unirest;              // Used to make HTTP requests
import org.springframework.stereotype.Service;

@Service
public class CodeExecutionServiceImpl implements CodeExecutionService {

    private static final String PISTON_API_URL = "https://emkc.org/api/v2/piston/execute";

    @Override
    public String executeCode(CodeExecutionDTO request) {
        try {
            // ------------------------------
            // 1️⃣ Extract input from DTO
            // ------------------------------
            String language = request.getLanguage();
            String version = request.getVersion();
            String code = request.getCode();
            String stdin = request.getStdin();

            // ------------------------------
            // 2️⃣ Build JSON payload for Piston (org.json)
            // ------------------------------
            JSONObject payload = new JSONObject();   // org.json.JSONObject
            payload.put("language", language);
            payload.put("version", version);

            JSONArray filesArray = new JSONArray();  // org.json.JSONArray
            JSONObject fileObject = new JSONObject(); // org.json.JSONObject
            fileObject.put("name", "Main." + getFileExtension(language));
            fileObject.put("content", code);
            filesArray.put(fileObject);

            payload.put("files", filesArray);
            payload.put("stdin", stdin);

            // Print payload for debugging
            System.out.println("Payload → " + payload.toString(2));

            // ------------------------------
            // 3️⃣ Send HTTP POST request to Piston (kong.unirest)
            // ------------------------------
            HttpResponse<JsonNode> response = Unirest.post("https://emkc.org/api/v2/piston/execute") // kong.unirest.Unirest
                    .header("Content-Type", "application/json")
                    .body(payload.toString()) // send as JSON string
                    .asJson();               // returns kong.unirest.HttpResponse<kong.unirest.JsonNode>

            // ------------------------------
            // 4️⃣ Parse response JSON (kong.unirest)
            // ------------------------------
            kong.unirest.json.JSONObject body = response.getBody().getObject();      // kong.unirest.json.JSONObject
            System.out.println("Full Response → " + body.toString(2));

            kong.unirest.json.JSONObject run = body.getJSONObject("run");           // kong.unirest.json.JSONObject
            String stdout = run.optString("stdout", "");
            String stderr = run.optString("stderr", "");
            int exitCode = run.optInt("code", -1);

            // ------------------------------
            // 5️⃣ Return formatted output
            // ------------------------------
            return "Language: " + language +
                    "\nExit Code: " + exitCode +
                    "\n\nOutput:\n" + (stdout.isEmpty() ? "<no stdout>" : stdout) +
                    (stderr.isEmpty() ? "" : "\n\nError:\n" + stderr);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error executing code: " + e.getMessage();
        }
    }


    // Utility function for file extension
    private String getFileExtension(String language) {
        return switch (language.toLowerCase()) {
            case "python" -> "py";
            case "java" -> "java";
            case "c" -> "c";
            case "cpp" -> "cpp";
            case "javascript" -> "js";
            case "go" -> "go";
            case "ruby" -> "rb";
            case "php" -> "php";
            default -> "txt";
        };
    }
}