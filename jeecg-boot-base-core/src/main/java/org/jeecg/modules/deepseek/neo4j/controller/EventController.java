//package org.jeecg.modules.deepseek.neo4j.controller;
//
//import org.jeecg.modules.deepseek.neo4j.service.EventService;
//import org.jeecg.modules.deepseek.neo4j.vo.Event;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//import java.util.List;
//import java.util.Map;
//
//
//@RestController
//@RequestMapping("/events")
//public class EventController {
//    @Autowired
//    private EventService eventService;
//
//    @GetMapping("/{category}")
//    public  List<Map<String, Object>>SequencedCollectiongetEvents(@PathVariable String category) {
//        return eventService.getEventsByCategory(category);
//    }
//}
