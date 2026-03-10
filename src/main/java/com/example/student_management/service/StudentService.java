package com.example.student_management.service;

import com.example.student_management.entities.Student;
import com.example.student_management.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

// Indique que cette classe représente la couche service (logique métier)
// Elle fait le lien entre le contrôleur et le repository
@Service
public class StudentService {

    // Injection automatique du repository pour accéder à la base de données
    @Autowired
    private StudentRepository studentRepository;

    // Méthode utilisée pour enregistrer un nouvel étudiant ou mettre à jour un étudiant existant
    public Student save(Student student) {

        // La méthode save du repository va soit créer un nouvel enregistrement
        // soit mettre à jour un étudiant existant selon la présence de l'id
        return studentRepository.save(student);
    }

    // Méthode permettant de supprimer un étudiant en utilisant son identifiant
    public boolean delete(int id) {

        // On essaie de récupérer l'étudiant correspondant à l'id
        Optional<Student> studentOptional = Optional.ofNullable(studentRepository.findById(id));

        // Si l'étudiant existe dans la base
        if (studentOptional.isPresent()) {

            // On procède à la suppression
            studentRepository.delete(studentOptional.get());
            return true;
        }
        // Sinon on indique que la suppression n'a pas pu être faite
        else {
            return false;
        }
    }

    // Méthode qui retourne la liste de tous les étudiants présents dans la base
    public List<Student> findAll() {

        // Appel direct au repository pour récupérer tous les enregistrements
        return studentRepository.findAll();
    }

    // Méthode permettant de compter le nombre total d'étudiants
    public long countStudents() {

        // La méthode count est fournie par JpaRepository
        return studentRepository.count();
    }

    // Méthode personnalisée qui retourne le nombre d'étudiants par année
    public Collection<?> findNbrStudentByYear() {

        // Cette méthode utilise une requête définie dans StudentRepository
        return studentRepository.findNbrStudentByYear();
    }
}