open class AppUser(val username: String, val email: String) {
    open fun showBadge() = println("User: $username ($email)")
}

class StudentUser(username: String, email: String, val gpa: Double) : AppUser(username, email) {
    override fun showBadge() = println("Student: $username | GPA: $gpa")
}

class TeacherUser(username: String, email: String, val course: String) : AppUser(username, email) {
    override fun showBadge() = println("Teacher: $username | Course: $course")
}

fun main() {
    val users: List<AppUser> = listOf(
        StudentUser("ali_99", "ali@turath.edu.iq", 3.7),
        TeacherUser("dr_ibrahim", "ibrahim@turath.edu.iq", "CyB302")
    )
    for (u in users) u.showBadge()
}
