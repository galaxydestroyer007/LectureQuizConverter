package com.example.lecturequizconverter.network;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\n"}, d2 = {"Lcom/example/lecturequizconverter/network/GeminiApiService;", "", "generateContent", "Lretrofit2/Response;", "Lcom/example/lecturequizconverter/network/GeminiGenerateResponse;", "apiKey", "", "request", "Lcom/example/lecturequizconverter/network/GeminiGenerateRequest;", "(Ljava/lang/String;Lcom/example/lecturequizconverter/network/GeminiGenerateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface GeminiApiService {
    
    @retrofit2.http.POST(value = "v1beta/models/gemini-2.5-flash:generateContent")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object generateContent(@retrofit2.http.Header(value = "x-goog-api-key")
    @org.jetbrains.annotations.NotNull
    java.lang.String apiKey, @retrofit2.http.Body
    @org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.network.GeminiGenerateRequest request, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.example.lecturequizconverter.network.GeminiGenerateResponse>> $completion);
}