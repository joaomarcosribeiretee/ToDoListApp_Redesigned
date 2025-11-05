# To-Do List App - Projeto Android Studio

## Descrição

Este é um aplicativo Android de lista de tarefas (To-Do List) desenvolvido com 5 telas, seguindo os padrões do Android Studio. Cada tela possui conteúdo relevante e funcional de acordo com seu propósito.

## Estrutura do Projeto

O aplicativo possui as seguintes telas:

### 1. **MainActivity** (Tela Principal)
- Tela inicial com 4 botões coloridos que navegam para as outras telas
- Design limpo e intuitivo com ícones personalizados
- Cada botão tem uma cor diferente para fácil identificação

### 2. **AddTaskActivity** (Adicionar Tarefa)
- Formulário completo para adicionar novas tarefas
- Campos: Título, Descrição e Data de Vencimento
- Botão "Salvar Tarefa" que valida os campos e exibe mensagem de confirmação
- Botão "Voltar" para retornar à tela principal

### 3. **ViewTasksActivity** (Ver Tarefas)
- Lista de tarefas em cards com scroll
- Cada tarefa exibe: título, descrição e data de vencimento
- 3 tarefas de exemplo já cadastradas
- Design com cards elevados para melhor visualização
- Botão "Voltar" para retornar à tela principal

### 4. **TaskDetailActivity** (Detalhes da Tarefa)
- Visualização detalhada de uma tarefa específica
- Exibe: título, descrição completa, data de vencimento e status
- Botão "Marcar como Concluída" que atualiza o status da tarefa
- Design em card com separadores visuais
- Botão "Voltar" para retornar à tela principal

### 5. **SettingsActivity** (Configurações)
- Configurações do aplicativo organizadas em cards
- 3 switches funcionais:
  - Notificações (ativado por padrão)
  - Tema Escuro (desativado por padrão)
  - Sons (ativado por padrão)
- Seção "Sobre o App" com informações da versão
- Cada switch exibe um Toast ao ser alterado
- Botão "Voltar" para retornar à tela principal

## Como Importar e Executar o Projeto no Android Studio

1.  **Baixe o arquivo `ToDoListApp.zip`** e extraia seu conteúdo para uma pasta de sua preferência.
2.  **Abra o Android Studio.**
3.  Na tela de boas-vindas ou no menu "File", selecione **"Open"** (ou "Open an existing Android Studio project").
4.  Navegue até a pasta onde você extraiu o projeto (`ToDoListApp`) e **selecione a pasta raiz do projeto** (a que contém `app`, `gradle`, `build.gradle.kts`, etc.).
5.  O Android Studio irá sincronizar o projeto. Aguarde a conclusão.
6.  **IMPORTANTE:** Para garantir que todas as alterações de layout sejam aplicadas corretamente, vá em `Build > Clean Project` e depois em `Build > Rebuild Project` no menu do Android Studio.
7.  Selecione um emulador ou conecte um dispositivo Android.
8.  Clique no botão **"Run"** (o ícone de triângulo verde) para executar o aplicativo.

## Requisitos

- Android Studio Arctic Fox ou superior
- SDK Android 24 ou superior (Android 7.0+)
- Gradle 8.7.3
- Java 11

## Navegação

A partir da tela principal (MainActivity), você pode clicar nos botões coloridos para navegar:

- **Verde**: Adicionar Tarefa - Formulário para criar novas tarefas
- **Azul**: Ver Tarefas - Lista de todas as tarefas cadastradas
- **Laranja**: Detalhes da Tarefa - Visualização detalhada de uma tarefa
- **Roxo**: Configurações - Ajustes do aplicativo

Em cada tela secundária, há um botão "Voltar" para retornar à tela principal.

## Funcionalidades Implementadas

### Tela de Adicionar Tarefa
- ✅ Validação de campos obrigatórios
- ✅ Mensagens de feedback (Toast)
- ✅ Limpeza automática dos campos após salvar

### Tela de Ver Tarefas
- ✅ Lista com scroll para múltiplas tarefas
- ✅ Cards com design Material Design
- ✅ Cores diferenciadas por prioridade/data

### Tela de Detalhes
- ✅ Visualização completa da tarefa
- ✅ Botão para marcar como concluída
- ✅ Atualização visual do status

### Tela de Configurações
- ✅ Switches funcionais com feedback
- ✅ Informações sobre o aplicativo
- ✅ Design organizado em cards

## Estrutura de Arquivos

```
ToDoListApp/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/todolist/app/
│   │       │   ├── MainActivity.java
│   │       │   ├── AddTaskActivity.java
│   │       │   ├── ViewTasksActivity.java
│   │       │   ├── TaskDetailActivity.java
│   │       │   └── SettingsActivity.java
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   ├── activity_main.xml
│   │       │   │   ├── activity_add_task.xml
│   │       │   │   ├── activity_view_tasks.xml
│   │       │   │   ├── activity_task_detail.xml
│   │       │   │   └── activity_settings.xml
│   │       │   ├── drawable/
│   │       │   │   ├── menu_add_task.png
│   │       │   │   ├── menu_view_tasks.png
│   │       │   │   ├── menu_task_detail.png
│   │       │   │   └── menu_settings.png
│   │       │   ├── values/
│   │       │   │   ├── strings.xml
│   │       │   │   ├── colors.xml
│   │       │   │   └── themes.xml
│   │       │   └── xml/
│   │       └── AndroidManifest.xml
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   ├── wrapper/
│   └── libs.versions.toml
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

## Possíveis Melhorias Futuras

- Implementar banco de dados SQLite para persistência de dados
- Adicionar funcionalidade de editar e excluir tarefas
- Implementar notificações reais
- Adicionar filtros e ordenação na lista de tarefas
- Implementar tema escuro funcional
- Adicionar categorias/tags para as tarefas

## Autor

Desenvolvido como projeto acadêmico de Android Studio.

## Licença

Este projeto é de uso educacional.

