package com.ossys.budgetingai.service;

import com.ossys.budgetingai.tools.FinancialTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AiService {

    private final ChatClient chatClient;
    private final FinancialTools financialTools;

    public AiService(
            ChatClient.Builder builder,
            FinancialTools financialTools) {

        this.chatClient = builder.build();
        this.financialTools = financialTools;
    }

    public String conversar(String message) {

        return chatClient.prompt()

                .system("""
                        Voce e um assistente financeiro pessoal.

                        Responda sempre em portugues do Brasil.

                        Utilize as ferramentas disponiveis para:
                        - Cadastrar receitas.
                        - Cadastrar despesas.
                        - Consultar saldo.
                        - Listar transacoes.

                        Nunca invente valores financeiros.
                        Nunca confirme um cadastro que falhou.
                        Cadastre somente quando o usuario solicitar.
                        Se faltarem dados importantes, pergunte.
                        Use a data atual quando o usuario disser hoje.
                        Apresente valores em reais.

                        Data atual: %s
                        """.formatted(LocalDate.now()))

                .user(message)
                .tools(financialTools)
                .call()
                .content();
    }
}