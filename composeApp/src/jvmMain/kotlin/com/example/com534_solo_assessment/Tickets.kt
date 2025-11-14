package com.example.com534_solo_assessment

abstract class Ticket(val set_price: Double) {
    var price : Double = set_price
        set(new_price) {
            if (new_price >= 0.0) field = new_price
        }

    override fun toString(): String {
        return "Ticket price: £$price"
    }
}

class Single(set_price: Double) : Ticket(set_price) {
}

class Return(set_price: Double) : Ticket(set_price) {
}