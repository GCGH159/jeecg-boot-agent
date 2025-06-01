package org.jeecg.modules.deepseek.service.impl;

import org.jeecg.modules.deepseek.pojo.Note;
import org.jeecg.modules.deepseek.service.NoteService;
import org.jeecg.modules.deepseek.tools.WebNoteTools;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.neo4j.core.Neo4jClient;
import org.springframework.stereotype.Service;

import java.lang.reflect.RecordComponent;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private VectorStore vectorStore;
//    @Autowired
//    private Neo4jClient neo4jClient;
    // 假设使用一个简单的内存存储，实际应用中可能需要数据库
    private List<Note> notes = new ArrayList<>();
    
    // 模拟自增ID
    private Long idCounter = 0L;

    @Override
    public void saveNote(WebNoteTools.NoteTextParsingRequest content) {
//
//        var query = neo4jClient.query("");
//        query.run();


        // 创建新笔记
        Map<String, Object> metadata = Arrays.stream(content.getClass().getRecordComponents())
                .filter(rc -> !rc.getName().equals("noteContent")) // 排除 noteContent
                .collect(Collectors.toMap(
                        RecordComponent::getName,
                        rc -> {
                            try {
                                return (String) rc.getAccessor().invoke(content);
                            } catch (Exception e) {
                                return null;
                            }
                        },
                        (v1, v2) -> v1, // 合并策略
                        HashMap::new    // 指定 Map 实现
                ));
        vectorStore.add(List.of(new Document(content.noteContent(), metadata )));

    }

    @Override
    public List<Note> getAllNotes() {
        return new ArrayList<>(notes); // 返回副本防止外部修改
    }

    @Override
    public List<Note> searchNotes(String category) {
        return notes.stream()
                .filter(note -> note.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    @Override
    public List<String> getAllCategories() {
        return notes.stream()
                .map(Note::getCategory)
                .distinct()
                .collect(Collectors.toList());
    }
}

// 为了完整性，这里是建议的 Note 实体类
