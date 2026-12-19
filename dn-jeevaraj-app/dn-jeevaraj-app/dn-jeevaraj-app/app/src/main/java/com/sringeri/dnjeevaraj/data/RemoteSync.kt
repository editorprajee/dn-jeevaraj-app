package com.sringeri.dnjeevaraj.data

import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class SocialLinks(
    val facebook: String = "https://www.facebook.com/JeevarajDN/",
    val website: String = "https://www.bjp.org/shri-d-n-jeevaraj",
    val instagram: String = "https://www.instagram.com/dnjeevaraj/",
    val x: String = "https://x.com/jeevaraj_d",
    val youtube: String = "https://www.youtube.com/results?search_query=DN%20Jeevaraj%20Sringeri"
)

data class RemotePayload(
    val developments: List<DevelopmentItem>,
    val socialLinks: SocialLinks
)

object RemoteSync {
    const val DATA_URL =
        "https://raw.githubusercontent.com/editorprajee/dn-jeevaraj-app/main/dn-jeevaraj-app/data.json"

    fun fetch(): RemotePayload? {
        return try {
            val conn = (URL(DATA_URL).openConnection() as HttpURLConnection).apply {
                connectTimeout = 5000
                readTimeout = 5000
                requestMethod = "GET"
            }
            if (conn.responseCode != HttpURLConnection.HTTP_OK) return null
            val body = conn.inputStream.bufferedReader().use { it.readText() }
            conn.disconnect()

            val json = JSONObject(body)
            val socialJson = json.optJSONObject("social")
            val social = SocialLinks(
                facebook = socialJson?.optString("facebook")?.takeIf { it.isNotBlank() }
                    ?: SocialLinks().facebook,
                website = socialJson?.optString("website")?.takeIf { it.isNotBlank() }
                    ?: SocialLinks().website,
                instagram = socialJson?.optString("instagram")?.takeIf { it.isNotBlank() }
                    ?: SocialLinks().instagram,
                x = socialJson?.optString("x")?.takeIf { it.isNotBlank() }
                    ?: SocialLinks().x,
                youtube = socialJson?.optString("youtube")?.takeIf { it.isNotBlank() }
                    ?: SocialLinks().youtube
            )

            val devArray = json.optJSONArray("developments")
            val list = mutableListOf<DevelopmentItem>()
            if (devArray != null) {
                for (i in 0 until devArray.length()) {
                    val obj = devArray.getJSONObject(i)
                    list.add(
                        DevelopmentItem(
                            id = obj.getString("id"),
                            year = obj.getInt("year"),
                            periodLabel = obj.getString("periodLabel"),
                            title = BilingualText(
                                en = obj.getString("titleEn"),
                                kn = obj.getString("titleKn")
                            ),
                            category = BilingualText(
                                en = obj.getString("categoryEn"),
                                kn = obj.getString("categoryKn")
                            ),
                            description = BilingualText(
                                en = obj.getString("descriptionEn"),
                                kn = obj.getString("descriptionKn")
                            ),
                            source = BilingualText(
                                en = obj.getString("sourceEn"),
                                kn = obj.getString("sourceKn")
                            ),
                            isVerifiedPublicRecord = obj.optBoolean("isVerifiedPublicRecord", true)
                        )
                    )
                }
            }
            if (list.isEmpty()) return null
            RemotePayload(developments = list, socialLinks = social)
        } catch (_: Exception) {
            null
        }
    }
}
