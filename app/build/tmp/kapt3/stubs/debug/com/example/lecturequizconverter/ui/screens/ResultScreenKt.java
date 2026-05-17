package com.example.lecturequizconverter.ui.screens;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u001a\b\u0010\u0007\u001a\u00020\u0001H\u0003\u001a\u001e\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0003\u001a:\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0007\u001a#\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00010\u0006\u00a2\u0006\u0002\b\u0013H\u0003\u001a\u0016\u0010\u0014\u001a\u00020\u00012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0016H\u0003\u00a8\u0006\u0017"}, d2 = {"EmptyResultContent", "", "message", "", "ErrorContent", "onRetry", "Lkotlin/Function0;", "LoadingContent", "ResultContent", "result", "Lcom/example/lecturequizconverter/data/LectureQuizResult;", "onStartQuiz", "ResultScreen", "uiState", "Lcom/example/lecturequizconverter/viewmodel/LectureQuizUiState;", "onBack", "SectionCard", "title", "content", "Landroidx/compose/runtime/Composable;", "TextBulletList", "items", "", "app_debug"})
public final class ResultScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    public static final void ResultScreen(@org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.viewmodel.LectureQuizUiState uiState, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onRetry, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onStartQuiz) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void LoadingContent() {
    }
    
    @androidx.compose.runtime.Composable
    private static final void ErrorContent(java.lang.String message, kotlin.jvm.functions.Function0<kotlin.Unit> onRetry) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void EmptyResultContent(java.lang.String message) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void ResultContent(com.example.lecturequizconverter.data.LectureQuizResult result, kotlin.jvm.functions.Function0<kotlin.Unit> onStartQuiz) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void TextBulletList(java.util.List<java.lang.String> items) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void SectionCard(java.lang.String title, kotlin.jvm.functions.Function0<kotlin.Unit> content) {
    }
}