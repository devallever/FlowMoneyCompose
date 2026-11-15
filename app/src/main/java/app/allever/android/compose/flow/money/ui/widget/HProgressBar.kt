package app.allever.android.compose.flow.money.ui.widget

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.allever.android.compose.flow.money.R
import app.allever.android.compose.flow.money.theme.GreenDeep
import kotlin.math.max


@Composable
fun HProgressBar(
    progress: Float, // 0f ~ 1f
    modifier: Modifier = Modifier,
    progressColor: Color = Color(0xFF1A653E), // 进度填充色（深绿）
    trackColor: Color = Color(0xFFE1ECE6),    // 轨道背景色（浅绿）
    barHeight: Dp = 10.dp,
    animationDurationMillis: Int = 700
) {
    // 驱动进度平滑变化的动画状态
    var targetProgress by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(progress) {
        targetProgress = progress.coerceIn(0f, 1f)
    }

    val animatedProgress by animateFloatAsState(
        targetValue = targetProgress,
        animationSpec = tween(
            durationMillis = animationDurationMillis,
            easing = FastOutSlowInEasing
        ),
        label = "progressAnimation"
    )

    // 外层轨道
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(barHeight)
            .clip(CircleShape) // 两侧完全半圆倒角
            .background(trackColor)
    ) {
        // 内层进度条
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction = animatedProgress)
                .fillMaxHeight()
                .clip(CircleShape)
                .background(progressColor)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CapsuleProgressBarPreview() {
    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 顶部主进度条样式（43.8%）
        HProgressBar(
            progress = 0.438f,
            progressColor = Color(0xFF1A653E),
            trackColor = Color(0xFFE1ECE6),
            barHeight = 10.dp
        )

        // 底部预警进度条样式（78%）
        HProgressBar(
            progress = 0.78f,
            progressColor = Color(0xFF9E6B0C),
            trackColor = Color(0xFFDBE7E1),
            barHeight = 6.dp
        )
    }
}

