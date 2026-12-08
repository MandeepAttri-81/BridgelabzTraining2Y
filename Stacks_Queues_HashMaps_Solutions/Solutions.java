import java.util.*;

// 1) Queue using two stacks
class QueueUsingStacks<T> {
    private final Stack<T> in = new Stack<>(), out = new Stack<>();
    public void enqueue(T x) { in.push(x); }
    public T dequeue() {
        if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
        if (out.isEmpty()) throw new NoSuchElementException("Queue is empty");
        return out.pop();
    }
    public boolean isEmpty() { return in.isEmpty() && out.isEmpty(); }
}

// 2) Recursive stack sort: smallest element ends up on top
class RecursiveStackSort {
    static void sort(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int x = s.pop(); sort(s); insertSorted(s, x);
    }
    static void insertSorted(Stack<Integer> s, int x) {
        if (s.isEmpty() || s.peek() <= x) { s.push(x); return; }
        int y=s.pop(); insertSorted(s,x); s.push(y);
    }
}

// 3) Stock span
class StockSpan {
    static int[] solve(int[] price) {
        int[] span=new int[price.length]; Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<price.length;i++) {
            while(!st.isEmpty() && price[st.peek()]<=price[i]) st.pop();
            span[i]=st.isEmpty()?i+1:i-st.peek(); st.push(i);
        }
        return span;
    }
}

// 4) Sliding window maximum
class SlidingWindowMaximum {
    static int[] solve(int[] a,int k) {
        if(k<=0 || k>a.length) throw new IllegalArgumentException("Invalid k");
        int[] ans=new int[a.length-k+1]; Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<a.length;i++) {
            while(!dq.isEmpty() && dq.peekFirst()<=i-k) dq.removeFirst();
            while(!dq.isEmpty() && a[dq.peekLast()]<=a[i]) dq.removeLast();
            dq.addLast(i);
            if(i>=k-1) ans[i-k+1]=a[dq.peekFirst()];
        }
        return ans;
    }
}

// 5) Circular tour / gas station: returns start index, or -1
class CircularTour {
    static int solve(int[] petrol,int[] cost) {
        if(petrol.length==0 || petrol.length!=cost.length) return -1;
        int total=0,tank=0,start=0;
        for(int i=0;i<petrol.length;i++) {
            int d=petrol[i]-cost[i]; total+=d; tank+=d;
            if(tank<0) { start=i+1; tank=0; }
        }
        return total>=0?start%petrol.length:-1;
    }
}

// 6) All zero-sum subarrays, inclusive [start,end] pairs
class ZeroSumSubarrays {
    static List<int[]> solve(int[] a) {
        List<int[]> ans=new ArrayList<>();
        Map<Long,List<Integer>> seen=new HashMap<>();
        long sum=0; seen.computeIfAbsent(0L,z->new ArrayList<>()).add(-1);
        for(int i=0;i<a.length;i++) {
            sum+=a[i]; List<Integer> prev=seen.get(sum);
            if(prev!=null) for(int p:prev) ans.add(new int[]{p+1,i});
            seen.computeIfAbsent(sum,z->new ArrayList<>()).add(i);
        }
        return ans;
    }
}

// 7) Pair with target sum: existence
class PairWithSum {
    static boolean exists(int[] a,int target) {
        Set<Integer> seen=new HashSet<>();
        for(int x:a) { if(seen.contains(target-x)) return true; seen.add(x); }
        return false;
    }
}

// 8) Longest consecutive sequence
class LongestConsecutive {
    static int solve(int[] a) {
        Set<Integer> set=new HashSet<>(); for(int x:a)set.add(x);
        int best=0;
        for(int x:set) {
            if(x!=Integer.MIN_VALUE && set.contains(x-1)) continue;
            int len=1,cur=x;
            while(cur!=Integer.MAX_VALUE && set.contains(cur+1)){cur++;len++;}
            best=Math.max(best,len);
        }
        return best;
    }
}

// 9) Basic custom hash map with separate chaining (no resizing)
class SimpleHashMap<K,V> {
    private static class Node<K,V>{K key;V value;Node<K,V> next;Node(K k,V v){key=k;value=v;}}
    private Node<K,V>[] buckets; private int size=0;
    @SuppressWarnings("unchecked")
    SimpleHashMap(int capacity){buckets=(Node<K,V>[])new Node[Math.max(4,capacity)];}
    private int index(Object key){return (key==null?0:(key.hashCode()&0x7fffffff))%buckets.length;}
    public void put(K key,V value){
        int i=index(key);
        for(Node<K,V> n=buckets[i];n!=null;n=n.next)
            if(Objects.equals(n.key,key)){n.value=value;return;}
        Node<K,V> n=new Node<>(key,value);n.next=buckets[i];buckets[i]=n;size++;
    }
    public V get(K key){
        for(Node<K,V> n=buckets[index(key)];n!=null;n=n.next)
            if(Objects.equals(n.key,key))return n.value;
        return null;
    }
    public boolean containsKey(K key){
        for(Node<K,V> n=buckets[index(key)];n!=null;n=n.next)
            if(Objects.equals(n.key,key))return true;
        return false;
    }
    public boolean remove(K key){
        int i=index(key);Node<K,V> prev=null,cur=buckets[i];
        while(cur!=null){
            if(Objects.equals(cur.key,key)){
                if(prev==null)buckets[i]=cur.next;else prev.next=cur.next;
                size--;return true;
            }
            prev=cur;cur=cur.next;
        }
        return false;
    }
    public int size(){return size;}
}

// 10) Two Sum: returns the two indices, or {-1,-1}
class TwoSum {
    static int[] solve(int[] a,int target) {
        Map<Integer,Integer> index=new HashMap<>();
        for(int i=0;i<a.length;i++){
            int need=target-a[i];
            if(index.containsKey(need))return new int[]{index.get(need),i};
            index.put(a[i],i);
        }
        return new int[]{-1,-1};
    }
}
