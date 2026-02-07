package com.consumer.kafka.project.deserializer;

import com.consumer.kafka.project.model.Course;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.common.serialization.Deserializer;

import java.util.Map;

public class CourseDeserializer implements Deserializer<Course> {
    @Override public void close() {
    }
    @Override public void configure(Map<String, ?> arg0, boolean arg1) {
    }

    @Override
    public Course deserialize(String arg0, byte[] arg1) {
        ObjectMapper mapper = new ObjectMapper();
        Course user = null;
        try {
            user = mapper.readValue(arg1, Course.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
}
