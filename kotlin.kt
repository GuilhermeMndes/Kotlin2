package com.example.universo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val entrar =
            findViewById<Button>(R.id.btnEntrar)

        entrar.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ConteudoActivity::class.java
                )
            )

        }

    }

}

package com.example.universo

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ConteudoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_conteudo
        )

        val voltar =
            findViewById<Button>(R.id.btnVoltar)

        voltar.setOnClickListener {

            finish()

        }

    }

}

<?xml version="1.0" encoding="utf-8"?>

<LinearLayout
xmlns:android="http://schemas.android.com/apk/res/android"

android:layout_width="match_parent"
android:layout_height="match_parent"

android:orientation="vertical"

android:gravity="center"

android:padding="24dp"

android:background="#FFFFFF">

<TextView

android:layout_width="wrap_content"

android:layout_height="wrap_content"

android:text="✨ Bem-vindo"

android:textSize="36sp"

android:textStyle="bold"/>

<TextView

android:layout_width="wrap_content"

android:layout_height="wrap_content"

android:layout_marginTop="12dp"

android:text="Explore conteúdos simples e modernos"

android:textColor="#6B7280"/>

<Button

android:id="@+id/btnEntrar"

android:layout_width="match_parent"

android:layout_height="56dp"

android:layout_marginTop="32dp"

android:text="Entrar"/>

</LinearLayout>

<?xml version="1.0" encoding="utf-8"?>

<ScrollView
xmlns:android="http://schemas.android.com/apk/res/android"

android:layout_width="match_parent"

android:layout_height="match_parent">

<LinearLayout

android:layout_width="match_parent"

android:layout_height="wrap_content"

android:orientation="vertical"

android:padding="24dp">

<TextView

android:layout_width="wrap_content"

android:layout_height="wrap_content"

android:text="🚀 Universo"

android:textSize="32sp"

android:textStyle="bold"/>

<TextView

android:layout_width="match_parent"

android:layout_height="wrap_content"

android:layout_marginTop="20dp"

android:text="🌎 Terra — Nosso planeta abriga vida."/>

<TextView

android:layout_width="match_parent"

android:layout_height="wrap_content"

android:layout_marginTop="16dp"

android:text="☀️ Sol — Fonte de energia."/>

<TextView

android:layout_width="match_parent"

android:layout_height="wrap_content"

android:layout_marginTop="16dp"

android:text="🌌 Galáxias — Bilhões espalhadas pelo universo."/>

<TextView

android:layout_width="match_parent"

android:layout_height="wrap_content"

android:layout_marginTop="16dp"

android:text="🪐 Saturno — Conhecido pelos anéis."/>

<Button

android:id="@+id/btnVoltar"

android:layout_width="match_parent"

android:layout_height="56dp"

android:layout_marginTop="32dp"

android:text="Voltar"/>

</LinearLayout>

</ScrollView>

<application>

<activity
android:name=".ConteudoActivity"/>

<activity
android:name=".MainActivity">

<intent-filter>

<action
android:name="android.intent.action.MAIN"/>

<category
android:name="android.intent.category.LAUNCHER"/>

</intent-filter>

</activity>

</application>
