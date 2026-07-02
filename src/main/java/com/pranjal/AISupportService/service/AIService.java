package com.pranjal.AISupportService.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.generation.augmentation.ContextualQueryAugmenter;
import org.springframework.ai.rag.preretrieval.query.expansion.MultiQueryExpander;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pranjal.AISupportService.tools.AIsupporttools;

@Service
public class AIService {

	@Autowired ChatClient chatClient;
	 
	 @Autowired VectorStore vectorStore;
	 
	 @Autowired AIsupporttools trackeApplicationTools;
	 
	
	 
	public String AIsupport(String message){
		
		
		
		/*
		 * var ragadvisor=RetrievalAugmentationAdvisor.builder()
		 * .documentRetriever(VectorStoreDocumentRetriever.builder()
		 * .vectorStore(vectorStore).build()).build();
		 * 
		 */
		
		 var ragadvisor = RetrievalAugmentationAdvisor.builder()
		  .queryTransformers(RewriteQueryTransformer.builder()
		  .chatClientBuilder(chatClient.mutate().clone()).build())
		  .queryExpander(MultiQueryExpander.builder()
		  .chatClientBuilder(chatClient.mutate().clone()) .build()) .documentRetriever(
		  
		  VectorStoreDocumentRetriever.builder() .vectorStore(vectorStore).topK(3)
		  .similarityThreshold(0.3) .build()
		  
		  ).documentJoiner(new ConcatenationDocumentJoiner())
		  .queryAugmenter(ContextualQueryAugmenter.builder().build())
		 .documentPostProcessors() .build();
		 
		
		var response = chatClient.prompt()
		        .tools(trackeApplicationTools)
		        .advisors(ragadvisor)
		        .user(message)
		        .call()
		        .chatResponse();

		System.out.println(response);

		return response.getResult().getOutput().getText();
		
		
	}

	

}
