package com.example.lecturequizconverter.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000b2\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J!\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001bJ\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001fJ\u0019\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0019H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\"J)\u0010#\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020&2\u0006\u0010\'\u001a\u00020&H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010(J\f\u0010)\u001a\u00020\u0013*\u00020*H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006+"}, d2 = {"Lcom/example/lecturequizconverter/data/LectureQuizRepository;", "", "apiService", "Lcom/example/lecturequizconverter/network/GeminiApiService;", "dao", "Lcom/example/lecturequizconverter/db/LectureQuizDao;", "gson", "Lcom/google/gson/Gson;", "(Lcom/example/lecturequizconverter/network/GeminiApiService;Lcom/example/lecturequizconverter/db/LectureQuizDao;Lcom/google/gson/Gson;)V", "notes", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/lecturequizconverter/db/NoteEntity;", "getNotes", "()Lkotlinx/coroutines/flow/Flow;", "stats", "Lcom/example/lecturequizconverter/data/StatsSummary;", "getStats", "buildPrompt", "", "lectureText", "deserializeQuiz", "Lcom/example/lecturequizconverter/data/QuizQuestion;", "quizJson", "generate", "Lcom/example/lecturequizconverter/data/LectureQuizResult;", "apiKey", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNoteResult", "noteId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveGeneratedNote", "result", "(Lcom/example/lecturequizconverter/data/LectureQuizResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveQuizResult", "", "score", "", "total", "(JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractText", "Lcom/example/lecturequizconverter/network/GeminiGenerateResponse;", "app_debug"})
public final class LectureQuizRepository {
    @org.jetbrains.annotations.NotNull
    private final com.example.lecturequizconverter.network.GeminiApiService apiService = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.lecturequizconverter.db.LectureQuizDao dao = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.lecturequizconverter.db.NoteEntity>> notes = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<com.example.lecturequizconverter.data.StatsSummary> stats = null;
    
    public LectureQuizRepository(@org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.network.GeminiApiService apiService, @org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.db.LectureQuizDao dao, @org.jetbrains.annotations.NotNull
    com.google.gson.Gson gson) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.lecturequizconverter.db.NoteEntity>> getNotes() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<com.example.lecturequizconverter.data.StatsSummary> getStats() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object generate(@org.jetbrains.annotations.NotNull
    java.lang.String lectureText, @org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.lecturequizconverter.data.LectureQuizResult> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object saveGeneratedNote(@org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.data.LectureQuizResult result, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object saveQuizResult(long noteId, int score, int total, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getNoteResult(long noteId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.lecturequizconverter.data.LectureQuizResult> $completion) {
        return null;
    }
    
    private final java.util.List<com.example.lecturequizconverter.data.QuizQuestion> deserializeQuiz(java.lang.String quizJson) {
        return null;
    }
    
    private final java.lang.String buildPrompt(java.lang.String lectureText) {
        return null;
    }
    
    private final java.lang.String extractText(com.example.lecturequizconverter.network.GeminiGenerateResponse $this$extractText) {
        return null;
    }
}