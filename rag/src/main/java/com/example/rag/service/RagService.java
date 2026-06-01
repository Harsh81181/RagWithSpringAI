package com.example.rag.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;


@Service
public class RagService {

	private final ChatClient chatClient;
	private final VectorStore vectorStore;
	
	@Value("classpath:/static/sample-data.txt")
	private Resource resource;
	
	public RagService(ChatClient chatClient, VectorStore vectorStore) {
		super();
		this.chatClient = chatClient;
		this.vectorStore = vectorStore;
	}
	
	public String loadData() {
		TextReader textReader=new TextReader(resource);
		TokenTextSplitter splitter=new TokenTextSplitter();
		vectorStore.accept(splitter.apply(textReader.get()));
		return "Data Loaded";
	}
	
	public String askQuestion(String query,String userId) {
		return chatClient.prompt()
				.user(query)
				.advisors(spec->spec.param(ChatMemory.CONVERSATION_ID,userId))
				.advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
				.call()
				.content();
	}
	
}
