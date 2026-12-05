public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  public static <K, V> HashTable<K, V> emptyHashTable() {
    return new HashTable(null, 0);
  }

  @Override
  public V getItem(K key){
    int index = Math.floorMod(key.hashCode(), table.length);
    HashNode<K, V> currentNode = table[index];

    while( currentNode != null){
      if(currentNode.key().equals(key)){
        return currentNode.value();
      }
      currentNode = currentNode.rest();
    }

    throw new IllegalArgumentException("Key not in hash table");
  }

  @Override
  public void setItem(K key, V value) {
    // implement later
  }

  @Override
  public void removeItem(K key) {
    // implement later
  }

  @Override
  public boolean contains(K key) {
    // implement later
    return false;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public HashNode<K, V> entries() {
    // implement later
    return null;
  }

}
