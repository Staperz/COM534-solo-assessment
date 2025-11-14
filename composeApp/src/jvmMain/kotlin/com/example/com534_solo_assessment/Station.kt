package com.example.com534_solo_assessment

class Station (single_ticket: Single, return_ticket: Return, name: String) {
    val singleTicket = single_ticket
    val returnTicket = return_ticket
    var station_name = name

    var takings : Double = 0.0
        set(new_takings) {
            if (new_takings >= 0.0) field = new_takings
        }

    override fun toString(): String {
        return "station name: $station_name, single price: $singleTicket, return price: $returnTicket, takings: $takings"
    }

    fun editStation(Single_price: Double, Return_price: Double, Name: String, takings: Double? = null): Station {
        this.station_name = Name
        this.singleTicket.price = Single_price
        this.returnTicket.price = Return_price

        if (takings != null) {
            this.takings = takings
        }

        return this
    }

    fun editPrices(factor: Double): Station {
        this.singleTicket.price *= factor
        this.returnTicket.price *= factor
        return this
    }

    fun IncreaseTakings(takingsIncrease: Double): Station {
        this.takings += takingsIncrease
        return this
    }
}