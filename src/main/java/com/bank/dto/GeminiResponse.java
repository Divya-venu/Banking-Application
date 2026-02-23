package com.bank.dto;

import java.util.List;

public class GeminiResponse {
    public List<Candidate> candidates;

    public static class Candidate {
        public Content content;

        public Content getContent() {
            return content;
        }
    }

    public static class Content {
        public List<Part> parts;

        public List<Part> getParts() {
            return parts;
        }
    }

    public static class Part {
        public String text;

        public String getText() {
            return text;
        }
    }

    public List<Candidate> getCandidates() {
        return candidates;
    }
}
