package com.kamusgimmick.data;

import com.kamusgimmick.model.KamusEntry;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import java.util.Locale;

/**
 * Red Black Tree (BST berwarna) untuk menyimpan kata kamus.
 * Kunci: kata yang sudah dinormalisasi (huruf kecil, spasi dirapikan).
 * - Pencarian tepat: O(log n)
 * - Pencarian prefiks (autocomplete): O(log n + k) dengan traversal in-order
 *
 * Properti yang dijaga:
 * 1. Setiap node berwarna merah atau hitam.
 * 2. Root selalu hitam.
 * 3. Daun null dianggap hitam.
 * 4. Anak dari node merah pasti hitam (tidak ada dua merah berurutan).
 * 5. Jumlah node hitam dari root ke setiap daun sama.
 */
public final class RedBlackTree {
    private static final boolean RED = true;
    private static final boolean BLACK = false;

    private static final class Node {
        final String key;
        KamusEntry value;
        Node left;
        Node right;
        boolean color = RED;

        Node(String key, KamusEntry value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node root;
    private int size;

    public void put(String key, KamusEntry value) {
        if (key == null || value == null) {
            return;
        }
        root = insert(root, key, value);
        root.color = BLACK;
    }

    private Node insert(Node node, String key, KamusEntry value) {
        if (node == null) {
            size++;
            return new Node(key, value);
        }

        int compare = key.compareTo(node.key);
        if (compare < 0) {
            node.left = insert(node.left, key, value);
        } else if (compare > 0) {
            node.right = insert(node.right, key, value);
        } else {
            node.value = value; // kunci sama -> timpa nilainya
            return node;
        }

        // Perbaikan warna dan rotasi setelah penyisipan.
        if (isRed(node.right) && !isRed(node.left)) {
            node = rotateLeft(node);
        }
        if (isRed(node.left) && isRed(node.left.left)) {
            node = rotateRight(node);
        }
        if (isRed(node.left) && isRed(node.right)) {
            flipColors(node);
        }
        return node;
    }

    public KamusEntry get(String key) {
        Node current = root;
        while (current != null) {
            int compare = key.compareTo(current.key);
            if (compare < 0) {
                current = current.left;
            } else if (compare > 0) {
                current = current.right;
            } else {
                return current.value;
            }
        }
        return null;
    }

    public boolean contains(String key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }

    /** Semua nilai dalam urutan kunci terurut (in-order). */
    public Collection<KamusEntry> values() {
        List<KamusEntry> result = new ArrayList<>(size);
        inOrder(root, result);
        return result;
    }

    private void inOrder(Node node, List<KamusEntry> result) {
        if (node == null) {
            return;
        }
        inOrder(node.left, result);
        result.add(node.value);
        inOrder(node.right, result);
    }

    /**
     * Mengembalikan kunci pertama (maksimal 'limit') yang diawali 'prefix',
     * dalam urutan terurut. Dipakai untuk autocomplete tanpa Trie.
     */
    public List<String> keysWithPrefix(String prefix, int limit) {
        List<String> result = new ArrayList<>();
        if (prefix == null || limit <= 0) {
            return result;
        }

        Deque<Node> stack = new ArrayDeque<>();
        Node current = root;
        while (current != null) {
            if (current.key.compareTo(prefix) >= 0) {
                stack.push(current);
                current = current.left;
            } else {
                current = current.right;
            }
        }

        while (!stack.isEmpty() && result.size() < limit) {
            Node node = stack.pop();
            if (!node.key.startsWith(prefix)) {
                break;
            }
            result.add(node.key);

            current = node.right;
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
        }
        return result;
    }

    public int height() {
        return height(root);
    }

    private int height(Node node) {
        return node == null ? 0 : 1 + Math.max(height(node.left), height(node.right));
    }

    private boolean isRed(Node node) {
        return node != null && node.color == RED;
    }

    private Node rotateLeft(Node node) {
        Node x = node.right;
        node.right = x.left;
        x.left = node;
        x.color = node.color;
        node.color = RED;
        return x;
    }

    private Node rotateRight(Node node) {
        Node x = node.left;
        node.left = x.right;
        x.right = node;
        x.color = node.color;
        node.color = RED;
        return x;
    }

    private void flipColors(Node node) {
        node.color = !node.color;
        if (node.left != null) {
            node.left.color = !node.left.color;
        }
        if (node.right != null) {
            node.right.color = !node.right.color;
        }
    }

    public static String normalize(String text) {
        if (text == null) {
            return "";
        }
        return text.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
    }
}
