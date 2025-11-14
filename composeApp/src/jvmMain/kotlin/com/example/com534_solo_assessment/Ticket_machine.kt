package com.example.com534_solo_assessment
import java.time.InstantSource.system


class ticket_machine() {
    val origin_station = Station(Single(7.90), Return(13.10), "Southampton")
    val stations = mutableListOf<Station>()

    init {
        stations.add(origin_station)

        stations.add(Station(Single(10.3),Return(15.5), "Poole"))
        stations.add(Station(Single(15.5),Return(25.5), "Brighton"))
        stations.add(Station(Single(22.3),Return(35.5), "London Bridge"))
        stations.add(Station(Single(8.3),Return(13.5), "Bournemouth"))
    }

    fun searchForTickets(destinationInput: String, ticketTypeInput: String): Ticket? {
        val station = stations.firstOrNull { it.station_name.equals(destinationInput, true) }
            ?: return null

        return when (ticketTypeInput.lowercase()) {
            "s" -> station.singleTicket
            "r" -> station.returnTicket
            else -> null
        }
    }

    fun buyTicket(ticket: Ticket, insertedAmount: Double): String {
        if (insertedAmount < ticket.price)
            return "Not enough money inserted."

        val station = stations.firstOrNull { it.singleTicket === ticket || it.returnTicket === ticket }

        val destinationName = station?.station_name ?: "[DESTINATION STATION]"

        if (station != null) {
            station.IncreaseTakings(ticket.price)
        }

        val ticketTypeText = if (ticket is Single) "Single" else "Return"

        return "***\n" +
                "\n" +
                "${origin_station.station_name}\n" +
                "\n" +
                "to\n" +
                "\n" +
                "$destinationName\n" +
                "\n" +
                "Price: £${"%.2f".format(ticket.price)} [$ticketTypeText]\n" +
                "\n" +
                "***"
    }

    fun viewAllStations() : MutableList<String> {
        val allStations : MutableList<String> = mutableListOf()

        for (station in stations)
            allStations.add("$station\n")

        return allStations
    }

    fun addStation(s_price: Double, r_price: Double, name: String) {
        stations.add(Station(Single(s_price), Return(r_price), name))
    }
}

fun main() {
    val machine = ticket_machine()

    println("Are you a User (1) or Admin (2)?")
    val role = readln()

    if (role == "1"){
        println("User mode selected.")

        var ticket: Ticket? = null
        while (ticket == null){
            println("Where do you want to go? ")
            val destination = readln()
            println("Single or Return? (s/r) ")
            val ticketType = readln()

            ticket = machine.searchForTickets(destination, ticketType)

            if (ticket != null) {
                println(ticket)

                println("Insert money: ")
                val inputMoney = readln()

                println(machine.buyTicket(ticket, inputMoney.toDouble()))
            }
            else println("Destination does not exist. Try again.")
        }
    }
    else if (role == "2"){
        println("Admin mode selected.")

        var end: Boolean = false
        while (!end){
            print("Select option:\n" +
                    "1. view all destinations\n" +
                    "2. add destination\n" +
                    "3. edit station\n" +
                    "4. change all ticket prices by a certain factor\n" +
                    "9. to exit\n")
            val adminOption = readln().toInt()

            if (adminOption == 1) {
                for (station in machine.viewAllStations()){
                    print(station)
                }
            }
            else if (adminOption == 2) {
                print("Station name: ")
                val stationName = readln()

                print("Single price: ")
                val singlePrice = readln().toDouble()

                print("Return price: ")
                val returnPrice = readln().toDouble()

                machine.addStation(singlePrice, returnPrice, stationName)
            }
            else if (adminOption == 3) {
                var editStation: Station? = null

                while (editStation == null){
                    print("Station name to edit: ")
                    val stationName = readln()

                    for (station in machine.stations){
                        if (station.station_name == stationName)
                            editStation = station
                    }

                    if (editStation == null){
                        print("Station not found\n")
                    }
                }

                print("New station name: ")
                val stationName = readln()

                print("New single price: ")
                val singlePrice = readln().toDouble()

                print("New return price: ")
                val returnPrice = readln().toDouble()

                print("New takings (input nothing to keep existing takings): ")
                val newTakings = readln().toDouble()

                editStation.editStation(singlePrice, returnPrice, stationName, newTakings)
            }
            else if (adminOption == 4) {
                var editStation: Station? = null

                while (editStation == null){
                    print("Station name to edit: ")
                    val stationName = readln()

                    for (station in machine.stations){
                        if (station.station_name == stationName)
                            editStation = station
                    }

                    if (editStation == null){
                        print("Station not found\n")
                    }
                }

                println("Price factor change: ")
                val factor = readln().toDouble()

                editStation.editPrices(factor)
            }
            else if (adminOption == 9) {
                end = true
            }
            else println("Invalid option")
        }
    }
    else
        println("incorrect input")
}