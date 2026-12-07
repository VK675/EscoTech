package com.example.escotech

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// vazio por agora, depois vem da base de dados
val tarefasProfessor = listOf<Tarefa>()
val avisosProfessor = listOf<String>()

@Composable
fun ProfessorScreen(email: String, onSair: () -> Unit, modifier: Modifier = Modifier) {
    val nome = email.substringBefore("@")

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Olá, professor $nome!", style = MaterialTheme.typography.headlineSmall)
            Text(email, style = MaterialTheme.typography.bodyMedium)
        }

        item {
            Secao("Tarefas") {
                if (tarefasProfessor.isEmpty()) {
                    Text("Ainda não há tarefas.", style = MaterialTheme.typography.bodySmall)
                }
                tarefasProfessor.forEach { tarefa ->
                    Text("${tarefa.titulo} (${tarefa.disciplina}) até ${tarefa.prazo}")
                }
            }
        }

        item {
            Secao("Avisos") {
                if (avisosProfessor.isEmpty()) {
                    Text("Ainda não há avisos.", style = MaterialTheme.typography.bodySmall)
                }
                avisosProfessor.forEach { Text("• $it") }
            }
        }

        item {
            OutlinedButton(onClick = onSair, modifier = Modifier.fillMaxWidth()) {
                Text("Sair")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfessorScreenPreview() {
    ProfessorScreen(email = "p1000@professores.sefo.pt", onSair = {})
}
