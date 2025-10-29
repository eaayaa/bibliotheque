package com.eayaa.gestionbib

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AdapterLivres
    private lateinit var livres: MutableList<Livre>

    private lateinit var editTextTitre: TextInputEditText
    private lateinit var editTextPrix: TextInputEditText
    private lateinit var editTextImageUrl: TextInputEditText
    private lateinit var checkBoxDisponible: CheckBox
    private lateinit var buttonAjouter: Button
    private lateinit var radioModeSombre: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initialiserVues()
        initialiserRecyclerView()
        configurerBoutonAjouter()
        configurerModeSombre()
    }

    private fun initialiserVues() {
        editTextTitre = findViewById(R.id.editTextTitre)
        editTextPrix = findViewById(R.id.editTextPrix)
        editTextImageUrl = findViewById(R.id.editTextImageUrl)
        checkBoxDisponible = findViewById(R.id.checkBoxDisponibleInput)
        buttonAjouter = findViewById(R.id.buttonAjouter)
        radioModeSombre = findViewById(R.id.radioModeSombre)
        recyclerView = findViewById(R.id.recyclerViewLivres)
    }

    private fun initialiserRecyclerView() {
        // Initialiser avec quelques livres d'exemple
        livres = mutableListOf(
            Livre(
                "L'Étranger",
                150.0,
                "https://images-na.ssl-images-amazon.com/images/I/71bWbLCNguL.jpg",
                true
            ),
            Livre(
                "1984",
                180.0,
                "https://images-na.ssl-images-amazon.com/images/I/71kxa1-0mfL.jpg",
                true
            ),
            Livre(
                "Le Petit Prince",
                120.0,
                "https://images-na.ssl-images-amazon.com/images/I/71OZY035FKL.jpg",
                false
            )
        )

        adapter = AdapterLivres(livres)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }

    private fun configurerBoutonAjouter() {
        buttonAjouter.setOnClickListener {
            ajouterLivre()
        }
    }

    private fun ajouterLivre() {
        val titre = editTextTitre.text.toString().trim()
        val prixText = editTextPrix.text.toString().trim()
        val imageUrl = editTextImageUrl.text.toString().trim()
        val disponible = checkBoxDisponible.isChecked

        // Validation: Les champs ne doivent pas être vides
        if (titre.isEmpty()) {
            editTextTitre.error = "Le titre est obligatoire"
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        if (prixText.isEmpty()) {
            editTextPrix.error = "Le prix est obligatoire"
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        if (imageUrl.isEmpty()) {
            editTextImageUrl.error = "L'URL de l'image est obligatoire"
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        // Validation: URL valide
        if (!Patterns.WEB_URL.matcher(imageUrl).matches()) {
            editTextImageUrl.error = "URL invalide"
            Toast.makeText(this, "Veuillez entrer une URL valide", Toast.LENGTH_SHORT).show()
            return
        }

        // Validation: Prix supérieur à 0
        val prix = prixText.toDoubleOrNull()
        if (prix == null || prix <= 0) {
            editTextPrix.error = "Le prix doit être supérieur à 0"
            Toast.makeText(this, "Le prix doit être supérieur à 0", Toast.LENGTH_SHORT).show()
            return
        }

        // Créer et ajouter le livre
        val nouveauLivre = Livre(titre, prix, imageUrl, disponible)
        adapter.ajouterLivre(nouveauLivre)

        // Réinitialiser les champs
        editTextTitre.text?.clear()
        editTextPrix.text?.clear()
        editTextImageUrl.text?.clear()
        checkBoxDisponible.isChecked = false

        Toast.makeText(this, "Livre ajouté avec succès", Toast.LENGTH_SHORT).show()

        // Faire défiler vers le nouveau livre
        recyclerView.smoothScrollToPosition(adapter.itemCount - 1)
    }

    private fun configurerModeSombre() {
        radioModeSombre.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }
}