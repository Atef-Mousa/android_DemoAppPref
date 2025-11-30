package com.atefmousa.demoapppref

data class ProductClass(val name: String, val price: Int, val info: String,val id:String) {
    override fun toString(): String {
        return name
    }
}