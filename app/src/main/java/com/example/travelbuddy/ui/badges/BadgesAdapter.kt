package com.example.travelbuddy.ui.badges

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.travelbuddy.R
import com.example.travelbuddy.data.remote.model.BadgeDto

/**
 * BadgesAdapter
 * Adaptador para a RecyclerView de Medalhas.
 * Responsável por ligar os dados (BadgeDto) aos elementos visuais (XML).
 */
class BadgesAdapter(private val badges: List<BadgeDto>) : RecyclerView.Adapter<BadgesAdapter.BadgeViewHolder>() {

    class BadgeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val card: CardView = view.findViewById(R.id.cardBadge)
        val name: TextView = view.findViewById(R.id.tvBadgeName)
        val desc: TextView = view.findViewById(R.id.tvBadgeDesc)
        val status: TextView = view.findViewById(R.id.tvStatus)
        val icon: ImageView = view.findViewById(R.id.imgBadgeIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BadgeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_badge, parent, false)
        return BadgeViewHolder(view)
    }

    override fun onBindViewHolder(holder: BadgeViewHolder, position: Int) {
        val badge = badges[position]

        // Preenche texto com valores padrão caso venha null da API
        holder.name.text = badge.name ?: "Medalha"
        holder.desc.text = badge.description ?: "Sem descrição"

        // Verifica estado de desbloqueio
        val unlocked = badge.isUnlockedSafe()

        if (unlocked) {
            // Estilo VISUAL para medalha DESBLOQUEADA
            holder.card.setCardBackgroundColor(Color.WHITE)
            holder.name.setTextColor(Color.BLACK)
            holder.status.text = "CONQUISTADO!"
            holder.status.setTextColor(Color.parseColor("#4CAF50")) // Verde
            holder.icon.setColorFilter(Color.parseColor("#FFD700")) // Dourado
            holder.icon.alpha = 1.0f
        } else {
            // Estilo VISUAL para medalha BLOQUEADA
            holder.card.setCardBackgroundColor(Color.parseColor("#EEEEEE"))
            holder.name.setTextColor(Color.GRAY)
            holder.status.text = "BLOQUEADO"
            holder.status.setTextColor(Color.GRAY)
            holder.icon.setColorFilter(Color.GRAY)
            holder.icon.alpha = 0.5f
        }

        // Lógica simples para escolher o ícone com base no tipo
        when (badge.iconType) {
            "globe" -> holder.icon.setImageResource(android.R.drawable.ic_dialog_map)
            "plane" -> holder.icon.setImageResource(android.R.drawable.ic_dialog_info)
            else -> holder.icon.setImageResource(android.R.drawable.btn_star_big_on)
        }
    }

    override fun getItemCount() = badges.size
}