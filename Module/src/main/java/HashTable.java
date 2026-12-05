import java.util.Objects;

public class HashTable<K, V> implements MyMap<K, V> {
  private HashNode<K, V>[] table;
  private int size;

  public HashTable(HashNode<K, V>[] table, int size) {
    this.table = table;
    this.size = size;
  }

  // hash table equals method
  @Override
  public boolean equals(Object obj){
    if(obj instanceof HashTable){
      HashTable other = (HashTable)obj;

      return Objects.equals(obj, other);
    } else {
      return false;
    }
  }

  // Returns empty table
  public static <K, V> HashTable<K, V> emptyHashTable() {
    HashNode<K, V>[] table = new HashNode[10];
    return new HashTable(table, 0);
  }

  // Finds the value at a given key, returns error if no value @ key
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

  // Takes key & value and inserts into table w/ key % size
  @Override
  public void setItem(K key, V value) {
    int index = Math.floorMod(key.hashCode(), table.length);

    if(contains(key)){
      table[index] = replaceValue(table[index], key, value);
      return;
    }

    if(size + 1 > table.length){
      doubleTable();
      index = Math.floorMod(key.hashCode(), table.length);
    }

    table[index] = new HashNode<>(key, value, table[index]);
    size++;
  }

  // Helper method for setItem that replaces value at existing key
  public HashNode<K, V> replaceValue(HashNode<K, V> currentNode, K key, V value){
    if(currentNode.key().equals(key)){
      return new HashNode<>(currentNode.key(), value, currentNode.rest());
    }
    return new HashNode<>(currentNode.key(), currentNode.value(),
            replaceValue(currentNode.rest(), key, value));
  }

  // Helper method ofr setItem that doubles the table size & replaces values
  public void doubleTable(){
    HashNode<K, V>[] oldTable = table;
    table = new HashNode[oldTable.length * 2];
    size = 0;

    for( HashNode<K, V> valueChain : oldTable){
      HashNode<K, V> currentNode = valueChain;

      while(currentNode != null){
        setItem(currentNode.key(), currentNode.value());
        currentNode = currentNode.rest();
      }
    }
  }

  @Override
  public void removeItem(K key) {
    // implement later
  }

  @Override
  public boolean contains(K key) {
    int index = Math.floorMod(key.hashCode(), table.length);
    HashNode<K, V> currentNode = table[index];

    while(currentNode != null){
      if(currentNode.key().equals(key)){
        return true;
      }
      currentNode = currentNode.rest();
    }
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
