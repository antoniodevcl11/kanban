package com.antonio.task.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.antonio.task.R
import com.antonio.task.data.model.Status
import com.antonio.task.data.model.Task
import com.antonio.task.databinding.FragmentTodoBinding
import com.antonio.task.ui.adapter.TaskAdapter


class TodoFragment : Fragment() {

    private var _binding: FragmentTodoBinding? = null
    private val binding get() = _binding!!

    private lateinit var taskAdapter: TaskAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initListeners()
        initRecyclerViewTask()
        getTask()
    }

    private fun initListeners(){
        binding.floatingActionButton2.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_formTaskFragment)
        }
    }

    private fun initRecyclerViewTask(){
        taskAdapter = TaskAdapter(requireContext()) {task, option -> optionSelected(task,option)}

        with(binding.recyclerViewTask){
            layoutManager = LinearLayoutManager(requireContext())
            setHasFixedSize(true)
            adapter = taskAdapter
        }
    }

    private fun optionSelected(task:Task, option: Int){
        when (option){
            TaskAdapter.SELECT_REMOVER -> {
                Toast.makeText(requireContext(), "Removendo ${task.description}", Toast.LENGTH_SHORT).show()
            }
            TaskAdapter.SELECT_EDIT -> {
                Toast.makeText(requireContext(), "Editando ${task.description}", Toast.LENGTH_SHORT).show()
            }
            TaskAdapter.SELECT_DETAILS -> {
                Toast.makeText(requireContext(), "Detalhes ${task.description}", Toast.LENGTH_SHORT).show()
            }
            TaskAdapter.SELECT_NEXT -> {
                Toast.makeText(requireContext(), "Próximo", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getTask(): List<Task> {
        val taskList = listOf(
            Task(id = "0", description = "Implementar sistema de notificações para alertar doações e novas mensagens", status = Status.TODO),
            Task(id = "1", description = "Desenvolver funcionalidade de favoritos para salvar roupas de interesse", status = Status.TODO),
            Task(id = "2", description = "Criar relatórios de doações e vendas para usuários e administradores", status = Status.TODO),
            Task(id = "3", description = "Adicionar suporte a múltiplos idiomas na aplicação (PT-BR/EN)", status = Status.TODO),
            Task(id = "4", description = "Integrar sistema com API de geolocalização para sugerir instituições próximas", status = Status.TODO),
        )
        taskAdapter.submitList(taskList)
        return taskList
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}