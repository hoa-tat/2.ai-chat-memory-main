package com.javatechie.rag;

import com.javatechie.entity.QuestionAnswer;
import com.javatechie.repository.QuestionAnswerRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class RAGDatabaseLoader {
    private final VectorStore vectorStore;
    private final QuestionAnswerRepository questionAnswerRepository;

    public RAGDatabaseLoader(VectorStore vectorStore, QuestionAnswerRepository faqRepository) {
        this.vectorStore = vectorStore;
        this.questionAnswerRepository = faqRepository;
    }

    //@PostConstruct
    public void loadDataFromDatabase() {

        List<QuestionAnswer> questionAnswers = questionAnswerRepository.findAll();

        List<Document> documents = questionAnswers.stream()
                .map(faq -> {
                    String content = "Question: " + faq.getQuestion() +
                            "\nAnswer: " + faq.getAnswer();
                    return new Document(content, Map.of("faq_id", faq.getId()));
                })
                .toList();

        TokenTextSplitter textSplitter = TokenTextSplitter.builder()
                .withChunkSize(20)
                .withMaxNumChunks(500)
                .build();

        List<Document> chunks = textSplitter.split(documents);

        vectorStore.add(chunks);
    }
}
