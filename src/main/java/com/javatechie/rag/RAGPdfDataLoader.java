package com.javatechie.rag;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RAGPdfDataLoader {

    private final VectorStore vectorStore;

    @Value("classpath:tieu_luan_thu_y.pdf")
    private Resource pdfResource;

    public RAGPdfDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    //@PostConstruct
    public void loadSampleDataToVectorStore() {
        // read data from database
        // create one customer support DB (question-answer)

        TikaDocumentReader documentReader = new TikaDocumentReader(pdfResource);
        List<Document> documents = documentReader.get();

        TextSplitter textSplitter = TokenTextSplitter.builder()
                .withChunkSize(50)
                .withMaxNumChunks(500)
                .build();

        List<Document> sampleData = textSplitter.split(documents);
        vectorStore.add(sampleData);
    }
}
