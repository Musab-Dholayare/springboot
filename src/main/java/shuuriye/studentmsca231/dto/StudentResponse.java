public static StudentResponse from (Student student) {
    return new StudentResponse(
            student.getId(),
            student.getName(),
            student.getEmail(),
            student.getAddress(), // kani waa inuu sidooda u shaqeeyaa
            student.getCourses());
}