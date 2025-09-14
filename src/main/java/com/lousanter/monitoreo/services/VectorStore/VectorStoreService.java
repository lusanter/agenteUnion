package com.lousanter.monitoreo.services.VectorStore;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.Filter;

import java.util.List;
import java.util.Map;

public abstract class VectorStoreService<T> {


    protected final VectorStore vectorStore;

    protected VectorStoreService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }
    protected abstract String buildContent(T entity);
    protected abstract String getTipo();
    protected abstract Integer getId(T entity);

    public void saveToVectorStore(T entity) {
        String contenido = buildContent(entity);
        Integer id = getId(entity);

        Map<String, Object> metadata = Map.of(
                "id", id,
                "tipo", getTipo()
        );

        Document doc = Document.builder()
                .text(contenido)
                .metadata(metadata)
                .build();

        vectorStore.add(List.of(doc));
    }
    public void deleteFromVectorStore(Integer id) {
        Filter.Expression expresion = new Filter.Expression(
                Filter.ExpressionType.AND,
                new Filter.Expression(Filter.ExpressionType.EQ, new Filter.Key("id"), new Filter.Value(id)),
                new Filter.Expression(Filter.ExpressionType.EQ, new Filter.Key("tipo"), new Filter.Value(getTipo()))
        );

        vectorStore.delete(expresion);
    }

}
