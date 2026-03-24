package com.example.a30daysapp.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30daysapp.R
import com.example.a30daysapp.data.SleepTip
import com.example.a30daysapp.ui.theme.A30DaysAppTheme
import com.example.a30daysapp.ui.theme.Shapes

@Composable
fun TipCard(
    modifier: Modifier = Modifier,
    tip: SleepTip,
){

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = modifier
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium
                )
            )
            .clickable { expanded = !expanded },
    ){
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_small))
        ){
            Text(
                text = stringResource(tip.dayResourceId),
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.padding(bottom = dimensionResource(R.dimen.padding_medium)))

            Text(
                text = stringResource(tip.adviceResourceId),
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(Modifier.padding(bottom = dimensionResource(R.dimen.padding_small)))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .size(dimensionResource(R.dimen.image_height))
                    .clip(Shapes.large)
            ){
                Image(
                    painter = painterResource(tip.imageResourceId),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(Modifier.padding(bottom = dimensionResource(R.dimen.padding_small)))

            if(expanded){
                Text(
                    text = stringResource(tip.adviceTextResourceId),
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun TipCardPreview(){
    A30DaysAppTheme{
        TipCard(
            tip =SleepTip(
                adviceResourceId = R.string.advice1,
                adviceTextResourceId = R.string.adviceText1,
                imageResourceId = R.drawable.foto1,
                dayResourceId = R.string.day1,
            )
        )
    }
}