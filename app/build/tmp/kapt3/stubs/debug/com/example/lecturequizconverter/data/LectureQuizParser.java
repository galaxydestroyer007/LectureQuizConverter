package com.example.lecturequizconverter.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00072\u0006\u0010\r\u001a\u00020\u0004H\u0002J\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0002J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002\u00a8\u0006\u0015"}, d2 = {"Lcom/example/lecturequizconverter/data/LectureQuizParser;", "", "()V", "normalizeCorrectAnswer", "", "answer", "options", "", "parse", "Lcom/example/lecturequizconverter/data/LectureQuizResult;", "content", "response", "parseBullets", "section", "parseQuiz", "Lcom/example/lecturequizconverter/data/QuizQuestion;", "sectionAfter", "text", "start", "sectionBetween", "end", "app_debug"})
public final class LectureQuizParser {
    @org.jetbrains.annotations.NotNull
    public static final com.example.lecturequizconverter.data.LectureQuizParser INSTANCE = null;
    
    private LectureQuizParser() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.lecturequizconverter.data.LectureQuizResult parse(@org.jetbrains.annotations.NotNull
    java.lang.String content, @org.jetbrains.annotations.NotNull
    java.lang.String response) {
        return null;
    }
    
    private final java.lang.String sectionBetween(java.lang.String text, java.lang.String start, java.lang.String end) {
        return null;
    }
    
    private final java.lang.String sectionAfter(java.lang.String text, java.lang.String start) {
        return null;
    }
    
    private final java.util.List<java.lang.String> parseBullets(java.lang.String section) {
        return null;
    }
    
    private final java.util.List<com.example.lecturequizconverter.data.QuizQuestion> parseQuiz(java.lang.String section) {
        return null;
    }
    
    private final java.lang.String normalizeCorrectAnswer(java.lang.String answer, java.util.List<java.lang.String> options) {
        return null;
    }
}