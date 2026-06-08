package kr.hose.dailypower

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kr.hose.dailypower.ui.theme.DailyPowerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DailyPowerTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "DAILY POWER",
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White.copy(alpha = 0.8f),
                    titleContentColor = Color(0xFF1A202C)
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { /* 새 루틴 생성 커밋 로직 */ },
                containerColor = Color(0xFFE91E63),
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = "Add") },
                text = { Text("새 루틴 커밋") }
            )
        },
        containerColor = Color(0xFFF5F7FA) // 연한 그레이 블루 톤의 미니멀 배경
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFFFFF), Color(0xFFE3E8EE))
                    )
                )
                .padding(16.dp)
        ) {
            Column {
                Text(
                    "내 운동 저장소 (Repositories)",
                    color = Color(0xFF2D3748),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(bottom = 20.dp)
                )
                
                val dummyRoutines = listOf("가슴/삼두 루틴 v2.1", "하체 파괴 루틴 v1.0", "어깨 깡패 프로젝트 v0.9")
                
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(dummyRoutines) { routine ->
                        RoutineCard(name = routine)
                    }
                }
            }
        }
    }
}

@Composable
fun RoutineCard(name: String) {
    // 리퀴드 글래스 (Liquid Glass) 효과를 위한 투명도 있는 카드
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.7f)
        ),
        border = androidx.compose.foundation.BorderStroke(
            1.dp, 
            Color.White.copy(alpha = 0.5f)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = name,
                    color = Color(0xFF1A202C),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "마지막 커밋: 2시간 전",
                    color = Color(0xFF718096),
                    fontSize = 13.sp
                )
            }
            IconButton(
                onClick = { /* 기록 보기 */ },
                modifier = Modifier.background(
                    Color(0xFFEDF2F7), 
                    shape = RoundedCornerShape(12.dp)
                )
            ) {
                Icon(
                    imageVector = Icons.Default.History,
                    contentDescription = "History",
                    tint = Color(0xFF4A5568)
                )
            }
        }
    }
}
