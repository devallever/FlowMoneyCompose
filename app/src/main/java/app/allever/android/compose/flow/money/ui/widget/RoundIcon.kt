package app.allever.android.compose.flow.money.ui.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import app.allever.android.compose.flow.money.R
import app.allever.android.compose.flow.money.theme.GreenDeep

@Composable
fun RoundIcon(
    iconId: Int,
    iconSize: Int = 20,
    iconColor: Color = Color.Unspecified,
    bgColor: Color = Color.Unspecified,
    //圆角
    cornerRadius: Int = 4,
    modifier: Modifier = Modifier
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip((RoundedCornerShape(cornerRadius.dp)))
            .background(bgColor)
    ) {
        Icon(
            painter = painterResource(iconId),
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(iconSize.dp)
        )
    }
}

//preview
@Preview(showBackground = true)
@Composable
fun RoundIconPreview() {
    RoundIcon(
        iconId = R.drawable.fm_ic_default_icon,
        iconColor = GreenDeep,
        bgColor = Color(0xFFE0EfE0),
        cornerRadius = 4,
        modifier = Modifier.size(40.dp)
    )
}
