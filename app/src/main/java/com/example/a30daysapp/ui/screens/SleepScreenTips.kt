package com.example.a30daysapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30daysapp.R
import com.example.a30daysapp.data.sleepTips
import com.example.a30daysapp.ui.theme.A30DaysAppTheme


@Composable
fun SleepTipScreen(
    modifier: Modifier = Modifier
){
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = modifier
                .padding(innerPadding)
        ) {
            items(sleepTips) { tip ->
                TipCard(
                    modifier = Modifier
                        .padding(
                            horizontal = dimensionResource(R.dimen.padding_medium),
                            vertical = dimensionResource( R.dimen.padding_small)
                        ),

                    tip = tip,
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SleepTipScreenPreview(){
    A30DaysAppTheme{
        SleepTipScreen()
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SleepTipScreenDarkPreview(){
    A30DaysAppTheme(darkTheme = true){
        SleepTipScreen()
    }
}