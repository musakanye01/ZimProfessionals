package com.app.zimprofessionals.model

import android.os.Parcel
import android.os.Parcelable
import kotlin.String

class AuthResponse(var token: String? = null, var expiration: String? = null) : Parcelable {

    constructor(parcel: Parcel) : this() {
        token = parcel.readString()
        expiration = parcel.readString()
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(token)
        parcel.writeString(expiration)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<AuthResponse> {
        override fun createFromParcel(parcel: Parcel): AuthResponse {
            return AuthResponse(parcel)
        }

        override fun newArray(size: Int): Array<AuthResponse?> {
            return arrayOfNulls(size)
        }
    }
}