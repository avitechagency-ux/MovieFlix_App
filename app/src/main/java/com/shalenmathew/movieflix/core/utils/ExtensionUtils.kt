package com.shalenmathew.movieflix.core.utils

import android.content.Context
import android.graphics.drawable.Drawable
import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestListener
import com.shalenmathew.movieflix.R

fun resolveImageModel(context: Context, url: Any?): Any? {
    return if (url is String && url.contains("drawable:")) {
        val drawableName = url.substringAfter("drawable:")
        val resId = context.resources.getIdentifier(drawableName, "drawable", context.packageName)
        if (resId != 0) resId else R.drawable.poster_bg
    } else {
        url
    }
}

fun ImageView.loadImage(
    url: Any?,
    placeholder: Drawable? = null,
    listener: RequestListener<Drawable>? = null,
    skipCache: Boolean = false,
) {
    try {
        val resolvedUrl = resolveImageModel(this.context, url)

        Glide.with(this.context)
            .load(resolvedUrl)
            .timeout(60000)
            .placeholder(placeholder)
            .error(R.drawable.poster_bg)
            .addListener(listener)
            .skipMemoryCache(skipCache)
            .diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)
            .into(this)
    } catch (e: IllegalArgumentException) {
        e.printStackTrace()
    }
}