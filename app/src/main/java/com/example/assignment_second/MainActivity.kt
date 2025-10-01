package com.example.assignment_second

import android.content.DialogInterface
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.assignment_second.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.Q1.setOnClickListener {
            val options = arrayOf("A) Python", "B) Java", "C) JavaScript", "D) Ruby")
            val selectedItems = mutableListOf<Int>()
            val builder1 = AlertDialog.Builder(this)
            builder1.setTitle("1.Which of the following is a statically typed programming language?\n")
            builder1.setMultiChoiceItems(options, null) { _, i, isChecked ->
                if (isChecked) {
                    selectedItems.add(i)
                } else if (selectedItems.contains(i)) {
                    selectedItems.remove(i)
                }
            }

            builder1.setPositiveButton("Submit") { _, _ ->
                if (selectedItems.size == 1 && selectedItems.contains(1)) {
                    Toast.makeText(this, "Correct! You selected the right answer.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Wrong answer. Correct answer is B) Java.", Toast.LENGTH_LONG).show()
                }
            }
            builder1.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder1.show()
        }

        binding.Q2.setOnClickListener {
            val options = arrayOf("A) Java Verified Machine", "B) Java Variable Manager", "C) Java Virtual Machine", "D) Java Visual Model")
            val selectedItems = mutableListOf<Int>()
            val builder2 = AlertDialog.Builder(this)
            builder2.setTitle("2. What does JVM stand for in Java?")
            builder2.setMultiChoiceItems(options, null) { _, i, isChecked ->
                if (isChecked) {
                    selectedItems.add(i)
                } else if (selectedItems.contains(i)) {
                    selectedItems.remove(i)
                }
            }

            builder2.setPositiveButton("Submit") { _, _ ->
                if (selectedItems.size == 1 && selectedItems.contains(2)) {
                    Toast.makeText(this, "Correct! You selected the right answer.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Wrong answer. Correct answer is C) Java Virtual Machine.", Toast.LENGTH_LONG).show()
                }
            }
            builder2.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder2.show()
        }
        binding.Q3.setOnClickListener {
            val options = arrayOf("A) JNDI", "B) JDBC", "C) JBDC", "D) JBDC++")
            val selectedItems = mutableListOf<Int>()
            val builder3 = AlertDialog.Builder(this)
            builder3.setTitle("3. Which of the following is used to connect Java with a database?")
            builder3.setMultiChoiceItems(options, null) { _, i, isChecked ->
                if (isChecked) {
                    selectedItems.add(i)
                } else if (selectedItems.contains(i)) {
                    selectedItems.remove(i)
                }
            }
            builder3.setPositiveButton("Submit") { _, _ ->
                if (selectedItems.size == 1 && selectedItems.contains(1)) {
                    Toast.makeText(this, "Correct! You selected the right answer.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Wrong answer. Correct answer is B) JDBC.", Toast.LENGTH_LONG).show()
                }
            }
            builder3.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder3.show()
        }
        binding.Q4.setOnClickListener {
            val options = arrayOf("A) func", "B) function", "C) define", "D) def")
            val selectedItems = mutableListOf<Int>()
            val builder4 = AlertDialog.Builder(this)
            builder4.setTitle("4. Which keyword is used to define a function in Python?")
            builder4.setMultiChoiceItems(options, null) { _, i, isChecked ->
                if (isChecked) {
                    selectedItems.add(i)
                } else if (selectedItems.contains(i)) {
                    selectedItems.remove(i)
                }
            }
            builder4.setPositiveButton("Submit") { _, _ ->
                if (selectedItems.size == 1 && selectedItems.contains(3)) {
                    Toast.makeText(this, "Correct! You selected the right answer.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Wrong answer. Correct answer is D) def.", Toast.LENGTH_LONG).show()
                }
            }
            builder4.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder4.show()
        }
        binding.Q5.setOnClickListener {
            val options = arrayOf("A) Inheritance", "B) Encapsulation", "C) Compilation", "D) Polymorphism")
            val selectedItems = mutableListOf<Int>()
            val builder4 = AlertDialog.Builder(this)
            builder4.setTitle("5. Which of the following is not a feature of OOP (Object-Oriented Programming)?")
            builder4.setMultiChoiceItems(options, null) { _, i, isChecked ->
                if (isChecked) {
                    selectedItems.add(i)
                } else if (selectedItems.contains(i)) {
                    selectedItems.remove(i)
                }
            }
            builder4.setPositiveButton("Submit") { _, _ ->
                if (selectedItems.size == 1 && selectedItems.contains(2)) {
                    Toast.makeText(this, "Correct! You selected the right answer.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Wrong answer. Correct answer is C) Compilation\n.", Toast.LENGTH_LONG).show()
                }
            }
            builder4.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            builder4.show()
        }
       binding.ExitBtn.setOnClickListener {
           val builder = AlertDialog.Builder(this)
           builder.setTitle("Are you sure")
           builder.setMessage("Do you want to close the app")
           builder.setIcon(R.drawable.exit_icon)
           builder.setPositiveButton("YES", DialogInterface.OnClickListener{dialogInterface, i ->
               finish()
           })
           builder.setNegativeButton("NO", DialogInterface.OnClickListener{dialogInterface, i ->

           })
           builder.show()
       }
    }
}