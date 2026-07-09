package com.kyron.service;

import com.kyron.dto.SoapNoteResponse;
import com.kyron.entity.Encounter;
import org.springframework.stereotype.Service;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AiService {

    private final GroqClient groqClient;


    public AiService(GroqClient groqClient){
        this.groqClient = groqClient;
    }

    public SoapNoteResponse generateSoapNote(
            String transcript,
            List<Encounter> history,
            String templatePrompt
    ) {

        StringBuilder patientHistory = new StringBuilder();

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

        for (Encounter previous : history) {

            // Skip encounters that don't have generated SOAP notes yet
            if (previous.getAssessment() == null
                    || previous.getAssessment().isBlank()) {
                continue;
            }

            patientHistory.append("Previous visit (")
                    .append(previous.getCreatedAt().format(formatter))
                    .append(")\n");

            if (previous.getSubjective() != null
                    && !previous.getSubjective().isBlank()) {

                patientHistory.append("Subjective: ")
                        .append(previous.getSubjective())
                        .append("\n");
            }

            if (previous.getObjective() != null
                    && !previous.getObjective().isBlank()) {

                patientHistory.append("Objective: ")
                        .append(previous.getObjective())
                        .append("\n");
            }

            if (previous.getAssessment() != null
                    && !previous.getAssessment().isBlank()) {

                patientHistory.append("Assessment: ")
                        .append(previous.getAssessment())
                        .append("\n");
            }

            if (previous.getPlan() != null
                    && !previous.getPlan().isBlank()) {

                patientHistory.append("Plan: ")
                        .append(previous.getPlan())
                        .append("\n");
            }

            patientHistory.append("\n");
        }

        String historyText = patientHistory.isEmpty()
                ? "No previous encounters."
                : patientHistory.toString();

        String prompt = """
%s

Patient history:
%s

Current encounter transcript:
%s

Generate a professional SOAP note.

General Instructions:
- Use previous encounters only when clinically relevant.
- Previous encounter information is historical context only.
- Do not diagnose based solely on previous encounters.
- Do not copy previous notes verbatim.
- Update the assessment and plan using the current encounter.
- Suggest the most appropriate ICD-10 diagnosis when possible.
- Return ONLY valid JSON.

Expected JSON format:

{
  "subjective": "",
  "objective": "",
  "assessment": "",
  "plan": ""
}
""".formatted(
                templatePrompt,
                historyText,
                transcript
        );

        //System.out.println("========== AI PROMPT ==========");
       //  System.out.println(templatePrompt);
       //System.out.println("===============================");


        String content = groqClient.generate(prompt);
        //System.out.println(content);

        // Remove markdown fences
        content = content
                .replace("```json", "")
                .replace("```", "")
                .trim();

    // Keep only JSON object
        int start = content.indexOf("{");
        int end = content.lastIndexOf("}");

        if (start != -1 && end != -1) {
            content = content.substring(start, end + 1);
        }

       // System.out.println("CLEAN JSON:");
       // System.out.println(content);


        ObjectMapper objectMapper=  new ObjectMapper();
        JsonNode json =
                objectMapper.readTree(content);


        SoapNoteResponse soap =
                new SoapNoteResponse();

        soap.setSubjective(
                json.get("subjective").asText()
        );

        soap.setObjective(
                json.get("objective").asText()
        );

        soap.setAssessment(
                json.get("assessment").asText()
        );

        soap.setPlan(
                json.get("plan").asText()
        );


        return soap;

    }
}