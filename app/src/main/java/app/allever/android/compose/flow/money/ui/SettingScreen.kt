package app.allever.android.compose.flow.money.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import app.allever.android.compose.flow.money.MainViewModel
import app.allever.android.compose.flow.money.R
import app.allever.android.compose.flow.money.lib.toast
import app.allever.android.compose.flow.money.theme.GreenDeep
import app.allever.android.compose.flow.money.theme.GreenLight
import app.allever.android.compose.flow.money.theme.GreenMiddle
import app.allever.android.compose.flow.money.ui.widget.RoundIcon
import coil.compose.AsyncImage

@Composable
fun SettingScreen(viewModel: MainViewModel, navController: NavController) {
    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            item {
                //userinfo
                UserInfo(viewModel)
            }

            item {
                //记账偏好
                RecordSetting(viewModel)
            }
        }
    }
}

@Composable
private fun UserInfo(viewModel: MainViewModel) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 16.dp, start = 16.dp, end = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                //avatar
                Box(modifier = Modifier.size(56.dp)) {
                    AsyncImage(
                        model = "https://img2.baidu.com/it/u=528367347,3345798634&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=500",
                        contentDescription = "avatar",
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(
                                CircleShape
                            )
                    )
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(GreenDeep)
                            .align(Alignment.BottomEnd)
                    ) {
                        AsyncImage(
                            model = R.drawable.fm_ic_check,
                            contentDescription = "edit",
                            colorFilter = ColorFilter.tint(Color.White),
                            modifier = Modifier
                                .size(16.dp)
                                .padding(2.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .align(Alignment.CenterVertically)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "林晨",
                            modifier = Modifier,
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            lineHeight = 16.sp
                        )

                        Row(
                            modifier = Modifier
                                .padding(horizontal = 8.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(GreenMiddle)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                                .align(Alignment.CenterVertically)
                        ) {
                            AsyncImage(
                                model = R.drawable.fm_ic_badge,
                                contentDescription = "badge",
                                modifier = Modifier
                                    .padding(vertical = 2.dp)
                                    .size(12.dp)
                                    .align(Alignment.CenterVertically)

                            )
                            //text flowMoney会员
                            Text(
                                text = "flowMoney会员",
                                color = Color.Black,
                                fontSize = 10.sp,
                                lineHeight = 12.sp,
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 2.dp)
                            .fillMaxWidth()
                    ) {
                        //circle dot
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(GreenDeep)
                                .align(Alignment.CenterVertically)
                        )
                        //text 云端数据已同步
                        Text(
                            text = "云端数据已同步",
                            color = Color.Black,
                            fontSize = 12.sp,
                            lineHeight = 16.sp,
                            modifier = Modifier
                                .padding(horizontal = 4.dp)
                                .align(Alignment.CenterVertically)
                        )
                    }
                }

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFE9F7EF))
                        .align(Alignment.CenterVertically)
                ) {
                    //image
                    AsyncImage(
                        model = R.drawable.fm_ic_arrow_right,
                        contentDescription = "edit",
                        modifier = Modifier
                            .size(24.dp)
                            .padding(2.dp)
                    )

                }
            }
        }
    }
}


@Composable
private fun RecordSetting(viewModel: MainViewModel) {
    Column(modifier = Modifier.fillMaxWidth()) {
        ItemLabel("记账偏好", R.drawable.fm_ic_badge)

        //card
        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            ),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth()
            ) {
                TextItem(
                    R.drawable.fm_ic_default_icon, "每月起始日", "账单月度周期计算起点", "每月1日"
                )
                TextItem(
                    R.drawable.fm_ic_default_icon,
                    "默认记账币种",
                    "用于首页账本与报表统计汇率",
                    "CNY(¥)"
                ) {
                    toast("点击了默认记账币种")
                }
                SwitchItem(
                    R.drawable.fm_ic_default_icon,
                    "预算与超支提醒",
                    "达到当月预算80%及100%时预警",
                    viewModel.switchRemind.value
                ) {
                    viewModel.switchRemind.value = !viewModel.switchRemind.value
                }
                SwitchItem(
                    R.drawable.fm_ic_default_icon,
                    "快速连续记账模式",
                    "保存一笔后直接停留在记账键盘页",
                    viewModel.switchQuickMode.value
                ) {
                    viewModel.switchQuickMode.value = !viewModel.switchQuickMode.value
                    toast("点击了快速连续记账模式")
                }
            }
        }
    }

    ItemLabel("数据与安全", R.drawable.fm_ic_data_safe)

    //card
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(vertical = 8.dp)
                .fillMaxWidth()
        ) {
            SwitchItem(
                R.drawable.fm_ic_default_icon, "自动云端备份", "多设备自动同步，防止丢失", viewModel.switchAutoBackup.value
            ) {
                viewModel.switchAutoBackup.value = !viewModel.switchAutoBackup.value
            }
            TextItem(
                R.drawable.fm_ic_default_icon,
                "导出数据",
                "本地冷备份与报表分析使用",
                "CSV/JSON"
            ) {
                toast("点击了导出数据")
            }
            SwitchItem(
                R.drawable.fm_ic_default_icon,
                "生物识别解锁",
                "切入后台需要指纹或面容识别",
                viewModel.switchLock.value
            ) {
                viewModel.switchLock.value = !viewModel.switchLock.value
            }
            TextItem(
                R.drawable.fm_ic_default_icon,
                "账本管理",
                "多账本分类归档与成员共享",
                "默认账本(共1个)"
            ) {
                toast("点击了账本管理")
            }
        }
    }
}

@Composable
private fun ItemLabel(label: String, icon: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 0.dp)
    ) {
        //image
        AsyncImage(
            model = icon,
            contentDescription = "label",
            colorFilter = ColorFilter.tint(GreenDeep),
            modifier = Modifier
                .size(24.dp)
                .padding(end = 8.dp)
        )
        //text label
        Text(
            text = label,
            color = Color.Black,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .weight(1f)
                .align(Alignment.CenterVertically)
        )
    }
}

@Composable
private fun TextItem(
    icon: Int, title: String, desc: String, value: String,
    onClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(vertical = 8.dp)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 0.dp)
        ) {

            RoundIcon(
                icon,
                24,
                bgColor = GreenLight,
                iconColor = GreenDeep,
                cornerRadius = 8,
                modifier = Modifier.size(48.dp)
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .align(Alignment.CenterVertically)
                    .weight(1f)
            ) {
                Text(
                    text = title,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    modifier = Modifier
                )
                Text(
                    text = desc,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    modifier = Modifier
                )
            }

            Row(modifier = Modifier.align(Alignment.CenterVertically)) {
                //text value
                Text(
                    text = value,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    modifier = Modifier.align(Alignment.CenterVertically)
                )

                Icon(
                    painter = painterResource(id = R.drawable.fm_ic_arrow_right),
                    contentDescription = "arrow_right",
                    modifier = Modifier
                        .size(24.dp)
                        .padding(start = 8.dp)
                        .align(Alignment.CenterVertically)
                )
            }


        }

        //line
        HorizontalDivider(
            color = Color.Gray,
            thickness = 0.4.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 80.dp, top = 8.dp)
        )
    }

}

@Composable
private fun SwitchItem(
    icon: Int, title: String, desc: String, value: Boolean,
    onClick: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .padding(vertical = 8.dp)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 0.dp)
        ) {

            RoundIcon(
                icon,
                24,
                bgColor = GreenLight,
                iconColor = GreenDeep,
                cornerRadius = 8,
                modifier = Modifier.size(48.dp)
            )
            Column(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .align(Alignment.CenterVertically)
                    .weight(1f)
            ) {
                Text(
                    text = title,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    modifier = Modifier
                )
                Text(
                    text = desc,
                    color = Color.Gray,
                    fontSize = 12.sp,
                    lineHeight = 12.sp,
                    modifier = Modifier
                )
            }

            Row(modifier = Modifier.align(Alignment.CenterVertically)) {
                Switch(
                    checked = value,
                    onCheckedChange = {
                        onClick()
                    },
                    modifier = Modifier.align(Alignment.CenterVertically)
                )
            }
        }

        //line
        HorizontalDivider(
            color = Color.Gray,
            thickness = 0.4.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 80.dp, top = 8.dp)
        )
    }

}


