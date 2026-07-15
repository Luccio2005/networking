package service;

import structures.ListaEnlazada;

public class Trie {
    private static class TrieNode {
        TrieNode[] children;
        ListaEnlazada postIds;

        public TrieNode() {
            children = new TrieNode[26];
            postIds = new ListaEnlazada();
        }
    }

    private TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insertar(String word, int postId) {
        TrieNode current = root;
        for (char c : word.toLowerCase().toCharArray()) {
            int index = c - 'a';
            if (index < 0 || index >= 26) continue; // ignorar caracteres no alfabéticos
            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }
            current = current.children[index];
        }
        current.postIds.insertarFinal(postId);
    }

    public ListaEnlazada buscar(String word) {
        TrieNode current = root;
        for (char c : word.toLowerCase().toCharArray()) {
            int index = c - 'a';
            if (index < 0 || index >= 26) return new ListaEnlazada();
            if (current.children[index] == null) {
                return new ListaEnlazada();
            }
            current = current.children[index];
        }
        return current.postIds;
    }
}