package com.dataprocessor.reader;

import com.dataprocessor.model.Student;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.testng.Assert.assertEquals;

public class StudentReaderTest {

    @Test
    public void trimsFieldsAndSkipsRowsWithTooFewColumns() throws IOException {
        Path csvFile = Files.createTempFile("students", ".csv");
        try {
            Files.write(csvFile, List.of(
                    " Alice , 20 , A ",
                    "malformed,row",
                    "Bob,22,B"));

            List<Student> students =
                    new StudentReader().readStudents(csvFile.toString());

            assertEquals(students.size(), 2);
            assertEquals(students.get(0).getName(), "Alice");
            assertEquals(students.get(0).getAge(), 20);
            assertEquals(students.get(0).getGrade(), "A");
            assertEquals(students.get(1).getName(), "Bob");
        } finally {
            Files.deleteIfExists(csvFile);
        }
    }

    @Test(expectedExceptions = IOException.class)
    public void reportsMissingInputFile() throws IOException {
        new StudentReader().readStudents(
                "missing-student-data-file.csv");
    }
}
