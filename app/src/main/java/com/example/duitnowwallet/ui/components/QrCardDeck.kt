package com.example.duitnowwallet.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.example.duitnowwallet.data.local.entity.QrCodeEntity
import kotlin.math.absoluteValue

@Composable
fun QrCardDeck(
    qrs: List<QrCodeEntity>,
    selectedIndex: Int,
    onIndexChanged: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    if (qrs.isEmpty()) return

    val pagerState = rememberPagerState(initialPage = selectedIndex) { qrs.size }

    LaunchedEffect(selectedIndex) {
        if (pagerState.currentPage != selectedIndex) {
            pagerState.animateScrollToPage(selectedIndex)
        }
    }
    LaunchedEffect(pagerState.currentPage) {
        onIndexChanged(pagerState.currentPage)
    }

    HorizontalPager(
        state = pagerState,
        modifier = modifier
            .fillMaxWidth()
            .height(420.dp),
        contentPadding = PaddingValues(horizontal = 48.dp),
        pageSpacing = (-32).dp,
        beyondViewportPageCount = 2
    ) { page ->
        val pageOffset = (
            (pagerState.currentPage - page) + pagerState.currentPageOffsetFraction
        ).absoluteValue.coerceIn(0f, 1f)

        val scale by animateFloatAsState(
            targetValue = 1f - (pageOffset * 0.12f),
            animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
            label = "scale"
        )
        val rotation by animateFloatAsState(
            targetValue = (pagerState.currentPageOffsetFraction * 8f) * if (page == pagerState.currentPage) 1f else 0f,
            label = "rotation"
        )

        androidx.compose.foundation.layout.Box(
            modifier = Modifier
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    rotationZ = rotation
                    alpha = 1f - (pageOffset * 0.3f)
                }
                .fillMaxWidth()
                .aspectRatio(0.68f)
        ) {
            // DuitNowQrCard(qr = qrs[page]) — implement visual card here
        }
    }
}
