package com.ruuha.bmscms

import co.uk.rushorm.core.RushSearch
import java.util.ArrayList

object MyDataManager {

    @JvmStatic
    fun getEvents(): ArrayList<EventHelper> {
        val events = RushSearch().find(EventHelper::class.java)
        return ArrayList(events)
    }

    @JvmStatic
    fun add(eh: EventHelper): Boolean {
        return try {
            eh.save()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    @JvmStatic
    fun update(id: String, eventHelper: EventHelper): Boolean {
        return try {
            val eh = RushSearch().whereId(id).findSingle(EventHelper::class.java)
            eh.name = eventHelper.name
            eh.description = eventHelper.description
            eh.save()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    @JvmStatic
    fun find(id: String): EventHelper? {
        return try {
            RushSearch().whereId(id).findSingle(EventHelper::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    @JvmStatic
    fun delete(eventHelper: EventHelper): Boolean {
        return try {
            val eh = RushSearch().whereId(eventHelper.id).findSingle(EventHelper::class.java)
            eh.delete()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
