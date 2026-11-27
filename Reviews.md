

| Review Category | Issue | Details |
| :---- | :---- | :---- |
| Input Validation | Accepts an empty string for a name | Names should be checked if null/empty with .isBlank() |
| Input Validation | Accepts unrealistic age | Age of \-5 should be rejected. Ages should be validated within realistic range. |
| Input Validation | Accepts unrealistic grade | Grade of 150 should be rejected since it is not in the proper range. |
| Logical Errors | Duplicate student records | Accepted John twice to the system. Should check if a student is already in the system. |
| Logical Errors | Loss of student age and grade data  | The array students only store names (n), age and grade are not displayed. |
| Exception Handling | No null checks or exception handling | Null inputs are rejected and should be checked |
| Naming Conventions | Non-descriptive parameter and variable names  | Using n, g, a, and s for variables and parameters affects readability. User their proper names like name, grade, age, and students |
| Naming Conventions | Vague method names  | add() and display() are generic, use descriptive method names like addStudent() and displayStudents() |
| Duplicate Code | Repeated System.out.println statements  | Four separate System.out.println calls are used to format a single student's output. Defining a Student class with an overridden toString() method eliminates repeated print logic across add() and display().  |
| Maintainability  | Poor object-oriented design and static coupling  | Storing parallel primitives instead of a dedicated Student object and relying entirely on static fields/methods makes it difficult to add new fields (like student ID or email), search records, or run unit tests.  |

