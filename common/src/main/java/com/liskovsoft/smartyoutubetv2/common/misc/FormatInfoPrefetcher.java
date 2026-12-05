package com.liskovsoft.smartyoutubetv2.common.misc;

import android.os.Handler;
import android.os.Looper;

import com.liskovsoft.smartyoutubetv2.common.app.models.data.Video;

/**
 * TUBIO: faster video start.<br/>
 * When the user rests on a video card, the stream info (the slowest part of opening a video: several API calls)
 * is fetched in the background. FormatInfoWrapper caches the last result per videoId and its lookup is synchronized,
 * so a click during an in-flight prefetch simply waits for it instead of starting over.<br/>
 * Debounced: scrolling through a row fires nothing; only a card that stays focused is prefetched.
 */
public final class FormatInfoPrefetcher {
    private static final long DWELL_MS = 700;
    private static final Handler sHandler = new Handler(Looper.getMainLooper());
    private static Video sPending;
    private static final long REPEAT_MS = 30_000;
    private static String sLastVideoId;
    private static long sLastTimeMs;
    private static final Runnable sPrefetch = FormatInfoPrefetcher::run;

    private FormatInfoPrefetcher() {
    }

    /**
     * Call on every focused (selected) video card.
     */
    public static void onVideoFocused(Video video) {
        sHandler.removeCallbacks(sPrefetch);

        if (!isPrefetchable(video)) {
            sPending = null;
            return;
        }

        sPending = video;
        sHandler.postDelayed(sPrefetch, DWELL_MS);
    }

    /**
     * Stop a pending prefetch (e.g. the screen is closing).
     */
    public static void cancel() {
        sHandler.removeCallbacks(sPrefetch);
        sPending = null;
    }

    private static void run() {
        Video video = sPending;
        sPending = null;

        long now = System.currentTimeMillis();

        // Same card again shortly after: the request is in flight or cached. Re-firing would cancel it.
        if (video == null || (video.videoId.equals(sLastVideoId) && now - sLastTimeMs < REPEAT_MS)) {
            return;
        }

        sLastVideoId = video.videoId;
        sLastTimeMs = now;
        MediaServiceManager.instance().loadFormatInfo(video, formatInfo -> {});
    }

    private static boolean isPrefetchable(Video video) {
        return video != null
                && video.videoId != null
                && !video.isUpcoming
                && !video.isLive; // live info expires fast and is cheap to skip
    }
}
