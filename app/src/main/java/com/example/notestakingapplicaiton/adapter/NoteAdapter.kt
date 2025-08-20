package com.example.notestakingapplicaiton.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.notestakingapplicaiton.databinding.NoteLayoutBinding
import com.example.notestakingapplicaiton.fragments.HomeFragmentDirections
import com.example.notestakingapplicaiton.model.Note
import java.util.*


class NoteAdapter : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    class NoteViewHolder(var itemBinding : NoteLayoutBinding)
        : RecyclerView.ViewHolder(itemBinding.root)

            /*
            * DiffUtil
            *
            * the purpose of using diffUtil that is a utility class that can calculate the
            * difference between two list and output a list of update operation
            * that convert the first list into second one
            *
             */

        private val differCallback = object : DiffUtil.ItemCallback<Note>(){
            override fun areItemsTheSame(
                oldItem: Note,
                newItem: Note
            ): Boolean {
               return  oldItem.id == newItem.id &&
                       oldItem.noteBody == newItem.noteBody &&
                       oldItem.noteTitle == newItem.noteTitle
            }

            override fun areContentsTheSame(
                oldItem: Note,
                newItem: Note
            ): Boolean {
              return  oldItem == newItem
            }

        }


        val differ = AsyncListDiffer(this,differCallback)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
        return NoteViewHolder(
            NoteLayoutBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
        )
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
      val currentNote = differ.currentList[position]

       holder.itemBinding.tvNoteTitle.text = currentNote.noteTitle
        holder.itemBinding.tvNoteBody.text = currentNote.noteBody

        val random = Random()
        val color = Color.argb(255,
            random.nextInt(256),
            random.nextInt(256),
            random.nextInt(256)
        )

        holder.itemBinding.ibColor.setBackgroundColor(color)

        holder.itemView.setOnClickListener {
            val direction = HomeFragmentDirections.actionHomeFragmentToUpdateNoteFragment(currentNote)
            it.findNavController().navigate(direction)
        }

    }

    override fun getItemCount(): Int {
       return differ.currentList.size
    }



}