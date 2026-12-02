data class SecurityTool(val name: String, val category: String, val price: Double)
fun main () {
val tool1 = SecurityTool(“YubiKey 5”, “Hardware”, 55.0)
val too12 = SecurityTool(“YubiKey 5”, “Hardware”, 55.0)
println(tool1)
println(“Are they identical? ${tool1 == too12}”)
val saleTool = tool1.copy(price = 40.0)
println(“Sale version: $saleTool”)
}
Output:
SecurityTool(name=YubiKey 5, category=Hardware, price=55.0)
Are they identical? true
Sale version: SecurityTool(name=YubiKey 5, category=Hardware, price=40.0)