//package org.jeecg.modules.deepseek.neo4j.vo;
//
//import org.springframework.data.neo4j.core.schema.*;
//import lombok.Data;
//
//@Node("Event")
//@Data
//public class Event {
//    @Id @GeneratedValue
//    private Long id;
//
//    private String title;
//    private String timestamp;
//
//    @Relationship(type = "BELONGS_TO", direction = Relationship.Direction.OUTGOING)
//    private Category category;
//}
