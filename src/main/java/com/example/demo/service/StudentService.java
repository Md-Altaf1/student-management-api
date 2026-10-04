package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Student;
import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {
	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}

	public Student getStudentById(Long id) throws StudentNotFoundException {
		return studentRepository.findById(id)
				.orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
	}

	public void deleteStudent(Long id) {
		studentRepository.deleteById(id);
	}

	public Student updateStudent(Long id, Student student) {
		Student existingStudent = studentRepository.findById(id).orElse(null);

		if (existingStudent != null) {
			existingStudent.setName(student.getName());
			existingStudent.setEmail(student.getEmail());
			existingStudent.setAge(student.getAge());
			existingStudent.setCourse(student.getCourse());

			return studentRepository.save(existingStudent);
		}
		return null;
	}
}
