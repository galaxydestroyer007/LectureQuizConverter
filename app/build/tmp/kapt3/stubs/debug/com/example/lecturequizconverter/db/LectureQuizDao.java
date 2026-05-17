package com.example.lecturequizconverter.db;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00040\u0003H\'J\u001b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0019\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0005H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0007H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2 = {"Lcom/example/lecturequizconverter/db/LectureQuizDao;", "", "getAllNotes", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/lecturequizconverter/db/NoteEntity;", "getAllResults", "Lcom/example/lecturequizconverter/db/QuizResultEntity;", "getNoteById", "noteId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertNote", "note", "(Lcom/example/lecturequizconverter/db/NoteEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertQuizResult", "result", "(Lcom/example/lecturequizconverter/db/QuizResultEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
@androidx.room.Dao
public abstract interface LectureQuizDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertNote(@org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.db.NoteEntity note, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM notes ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.lecturequizconverter.db.NoteEntity>> getAllNotes();
    
    @androidx.room.Query(value = "SELECT * FROM notes WHERE id = :noteId LIMIT 1")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getNoteById(long noteId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.example.lecturequizconverter.db.NoteEntity> $completion);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object insertQuizResult(@org.jetbrains.annotations.NotNull
    com.example.lecturequizconverter.db.QuizResultEntity result, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.lang.Long> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM quiz_results ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.example.lecturequizconverter.db.QuizResultEntity>> getAllResults();
}