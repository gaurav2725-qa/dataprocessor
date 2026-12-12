package com.dataprocessor.processor;

import com.dataprocessor.model.Student;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertSame;

public class StudentProcessorTest {

    private final StudentProcessor processor = new StudentProcessor();

    @Test
    public void filtersGradesWithoutCaseSensitivityAndKeepsInputOrder() {
        Student first = new Student("Alice", 20, "A");
        Student second = new Student("Bob", 22, "B");
        Student third = new Student("Cara", 19, "a");

        List<Student> result = processor.filterByGrade(
                List.of(first, second, third), "a");

        assertEquals(result.size(), 2);
        assertSame(result.get(0), first);
        assertSame(result.get(1), third);
    }

    @Test
    public void findsOldestStudent() {
        Student youngest = new Student("Alice", 20, "A");
        Student oldest = new Student("Bob", 22, "B");

        assertSame(processor.getOldestStudent(List.of(youngest, oldest)),
                oldest);
    }

    @Test
    public void calculatesAverageAge() {
        double average = processor.getAverageAge(List.of(
                new Student("Alice", 20, "A"),
                new Student("Bob", 22, "B"),
                new Student("Cara", 19, "A")));

        assertEquals(average, 61.0 / 3.0, 0.0001);
    }
}
