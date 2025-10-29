package com.eayaa.gestionbib

import android.app.AlertDialog
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class AdapterLivres(private val livres: MutableList<Livre>) :
    RecyclerView.Adapter<AdapterLivres.LivreViewHolder>() {

    class LivreViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewLivre: ImageView = itemView.findViewById(R.id.imageViewLivre)
        val textViewTitre: TextView = itemView.findViewById(R.id.textViewTitre)
        val textViewPrix: TextView = itemView.findViewById(R.id.textViewPrix)
        val checkBoxDisponible: CheckBox = itemView.findViewById(R.id.checkBoxDisponible)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LivreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.livre_item, parent, false)
        return LivreViewHolder(view)
    }

    override fun onBindViewHolder(holder: LivreViewHolder, position: Int) {
        val livre = livres[position]

        holder.textViewTitre.text = livre.titre
        holder.textViewPrix.text = "${livre.prix} DH"
        holder.checkBoxDisponible.isChecked = livre.disponible

        // Charger l'image avec Glide
        Glide.with(holder.itemView.context)
            .load(livre.imageUrl)
            .placeholder(R.drawable.ic_book_placeholder)
            .error(R.drawable.ic_book_placeholder)
            .into(holder.imageViewLivre)

        // Gestion du clic sur l'élément
        holder.itemView.setOnClickListener {
            afficherDialogue(holder.itemView, livre)
        }
    }

    override fun getItemCount(): Int = livres.size

    private fun afficherDialogue(view: View, livre: Livre) {
        val dialogView = LayoutInflater.from(view.context)
            .inflate(R.layout.dialogue_livre_info, null)

        val textTitre = dialogView.findViewById<TextView>(R.id.dialogTitre)
        val textPrix = dialogView.findViewById<TextView>(R.id.dialogPrix)
        val textDisponibilite = dialogView.findViewById<TextView>(R.id.dialogDisponibilite)

        textTitre.text = "Titre: ${livre.titre}"
        textPrix.text = "Prix: ${livre.prix} DH"

        if (livre.disponible) {
            textDisponibilite.text = "Disponible"
            textDisponibilite.setTextColor(Color.GREEN)
        } else {
            textDisponibilite.text = "Non disponible"
            textDisponibilite.setTextColor(Color.RED)
        }

        AlertDialog.Builder(view.context)
            .setView(dialogView)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    fun ajouterLivre(livre: Livre) {
        livres.add(livre)
        notifyItemInserted(livres.size - 1)
    }
}