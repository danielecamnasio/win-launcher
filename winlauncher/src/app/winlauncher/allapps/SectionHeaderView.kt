/*
 * Copyright 2026, Win Launcher contributors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package app.winlauncher.allapps

import android.content.Context
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView
import com.android.launcher3.R
import com.android.launcher3.util.Themes

/** The letter heading (A, B, C...) shown above each group of apps in the app drawer. */
object SectionHeaderView {

    @JvmStatic
    fun create(context: Context, parent: ViewGroup): TextView = TextView(context).apply {
        layoutParams = RecyclerView.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT,
        )
        val density = resources.displayMetrics.density
        val side = (16 * density).toInt()
        setPadding(side, (20 * density).toInt(), side, (6 * density).toInt())
        gravity = Gravity.START or Gravity.CENTER_VERTICAL
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
        setTextColor(Themes.getAttrColor(context, android.R.attr.textColorPrimary))
        runCatching { ResourcesCompat.getFont(context, R.font.opensans_variable) }
            .getOrNull()
            ?.let { typeface = it }
        fontVariationSettings = "'wght' 600"
        isFocusable = false
        importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES
    }
}
