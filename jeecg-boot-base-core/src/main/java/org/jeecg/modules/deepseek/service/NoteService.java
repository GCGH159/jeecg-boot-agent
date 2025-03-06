package org.jeecg.modules.deepseek.service;

import org.jeecg.modules.deepseek.pojo.Note;
import org.jeecg.modules.deepseek.tools.WebNoteTools;

import java.util.List;

public interface NoteService {
    // 保存笔记
    void saveNote(WebNoteTools.NoteTextParsingRequest content);
    
    // 获取所有笔记种类（可能是指所有笔记列表）
    List<Note> getAllNotes();
    
    // 检索特定种类的笔记
    List<Note> searchNotes(String category);
    
    // 获取所有分类
    List<String> getAllCategories();
}