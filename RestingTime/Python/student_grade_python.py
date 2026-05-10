department_courses = {

"Math", "Physics", "Computer Scince", "Biology", "Chemistry",
"Statistics", "English", "Economics", "History",
"Philosophy", "Sociology", "Political Science", 
"Geography", "Philosophy", "Art",
"Music", "Engineering", "Law", "Medicine", "Business"

}

def create_student(students, department_courses):

    username = input("Enter student username: ")

  
    for student in students:
        if student["username"] == username:
            print("Username already exists")
            return

    name = input("Enter name: ")
    age = int(input("Enter age: "))

    courses = set()
    print("Enter courses (type 'done' to stop)")

    while True:
        course = input("Course: ")

        if course.lower() == "done":
            break

        if course not in department_courses:
            print("Course not allowed")
        else:
            courses.add(course)

    city = input("Enter city: ")
    zip_code = input("Enter zip code: ")

    student = {
        "username": username,
        "name": name,
        "age": age,
        "courses": courses,
        "address": {
            "city": city,
            "zip_code": zip_code
        }
    }

    students.append(student)
    print("Student created successfully")


def display_full_student(student):
    print("STUDENT FULL RECORD")
    for key, valuein student.items():
        print(f"{key}: {value}")


def display_student_courses(student):
    print("COURSES OFFERED:")
    for course in student["courses"]:
        print(course)

def display_zip_code(student):
    print("ZIP CODE:")
    print(student["address"]["zip_code"])

def display_city(student):
    print("CITY:")
    print(student["address"]["city"])

department_courses = {"CSC101", "MTH102", "PHY103", "GST104"}

students = [
    {
        "name": "Peter",
        "age": 22,
        "courses": {"CSC101", "MTH102"},
        "address": {
            "city": "Lagos",
            "zip_code": "100001"
        }
    }
]

















