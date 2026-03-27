data class Patient(val id: Int, val name: String, val disease: String)

class Hospital {
    private val patients = mutableListOf<Patient>()

    fun addPatient(id: Int, name: String, disease: String) {
        patients.add(Patient(id, name, disease))
        println("Patient added successfully!")
    }

    fun viewPatients() {
        if (patients.isEmpty()) {
            println("No patients found.")
            return
        }

        println("\n--- Patient List ---")
        for (p in patients) {
            println("ID: ${p.id}, Name: ${p.name}, Disease: ${p.disease}")
        }
    }

    fun searchPatient(id: Int) {
        val patient = patients.find { it.id == id }
        if (patient != null) {
            println("Patient Found → ID: ${patient.id}, Name: ${patient.name}, Disease: ${patient.disease}")
        } else {
            println("Patient not found!")
        }
    }

    fun dischargePatient(id: Int) {
        val removed = patients.removeIf { it.id == id }
        if (removed) {
            println("Patient discharged successfully!")
        } else {
            println("Patient not found!")
        }
    }
}

fun main() {
    val hospital = Hospital()

    while (true) {
        println(
            """
            
===== Hospital Menu =====
1. Add Patient
2. View Patients
3. Search Patient
4. Discharge Patient
5. Exit
Choose option:
""".trimIndent()
        )

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Enter Patient ID: ")
                val id = readLine()!!.toInt()
                print("Enter Patient Name: ")
                val name = readLine()!!
                print("Enter Disease: ")
                val disease = readLine()!!
                hospital.addPatient(id, name, disease)
            }

            2 -> hospital.viewPatients()

            3 -> {
                print("Enter Patient ID to search: ")
                val id = readLine()!!.toInt()
                hospital.searchPatient(id)
            }

            4 -> {
                print("Enter Patient ID to discharge: ")
                val id = readLine()!!.toInt()
                hospital.dischargePatient(id)
            }

            5 -> {
                println("Exiting...")
                return
            }

            else -> println("Invalid choice!")
        }
    }
}