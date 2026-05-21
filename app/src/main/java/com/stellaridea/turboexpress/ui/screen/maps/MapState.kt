package com.stellaridea.turboexpress.ui.screen.maps

import com.google.android.gms.maps.model.MapStyleOptions
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapUiSettings

data class MapState(
    val properties: MapProperties = MapProperties(
        mapStyleOptions = MapStyleOptions(MapsStyle.json),
        isMyLocationEnabled = true,
    ),
    val isFallouMap: Boolean = false,
    val uiSettings: MapUiSettings = MapUiSettings(
        zoomControlsEnabled = false
    )
)
