package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<T extends LLChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected final MutableNatural size = new MutableNatural();
  protected final MutableNatural size = new MutableNatural(0);
  // protected final Box<LLNode<Data>> headref = new Box<>();
  protected final Box<LLNode<Data>> headref = new Box<>();
  // protected final Box<LLNode<Data>> tailref = new Box<>();
  protected final Box<LLNode<Data>> tailref = new Box<>();
  // LLChainBase()
  protected LLChainBase() {
    
  }
  // LLChainBase(TraversableContainer<?, Data> con)
  protected LLChainBase(TraversableContainer<?, Data> con) {
    con.TraverseForward(dat -> {
      LLNode<Data> node = new LLNode<Data>(dat);
      if(tailref.Get() == null) headref.Set(node);
      else tailref.Get().GetNext().Set(node);
      tailref.Set(node);
      size.Increment();
      return false;
    });
  }

  /* ************************************************************************ */
  /* Specific member functions of LLChainBase                                 */
  /* ************************************************************************ */

  // ListFRefIterator
  protected class ListFRefIterator implements MutableForwardIterator<Box<LLNode<Data>>> {
    protected Box<LLNode<Data>> cur = headref;
    @Override public boolean IsValid() { return cur.Get() != null; }
    @Override public void Reset() { cur = headref; }
    @Override public Box<LLNode<Data>> GetCurrent() { return cur; }
    @Override public void SetCurrent(Box<LLNode<Data>> newcur) { cur.Set(newcur.Get()); }
    @Override public void Next() { cur = cur.Get().GetNext(); }
    @Override public Box<LLNode<Data>> DataNNext() { Box<LLNode<Data>> temp = cur; Next(); return temp; }
    }
  // FRefIterator
  protected MutableForwardIterator<Box<LLNode<Data>>> FRefIterator() {
  return new ListFRefIterator();
  }
  // ListBRefIterator
  protected class ListBRefIterator implements MutableBackwardIterator<Box<LLNode<Data>>>{
    protected final Vector<Box<LLNode<Data>>> links;
    protected long cur;

    protected ListBRefIterator() {
      links = new Vector<Box<LLNode<Data>>>(size.ToNatural());
      MutableForwardIterator<Box<LLNode<Data>>> it = FRefIterator();
      long i = 0;
      while(it.IsValid()) {
        links.SetAt(it.GetCurrent(), Natural.Of(i));
        it.Next();
        i++;
      }
      cur = i - 1;
    }
    @Override public boolean IsValid() { return cur >= 0; }
    @Override public void Reset() { cur = links.Size().ToLong() - 1; }
    @Override public Box<LLNode<Data>> GetCurrent() { return links.GetAt(Natural.Of(cur)); }
    @Override public void SetCurrent(Box<LLNode<Data>> newcur) { GetCurrent().Set(newcur.Get()); }
    @Override public void Prev() { cur--; }
    @Override public Box<LLNode<Data>> DataNPrev() { Box<LLNode<Data>> temp = GetCurrent(); Prev(); return temp; }
  }
  // BRefIterator
  protected MutableBackwardIterator<Box<LLNode<Data>>> BRefIterator() {
    return new ListBRefIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() { return size.ToNatural(); }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear() {
    headref.Set(null);
    tailref.Set(null);
    size.Assign(Natural.ZERO);
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

  // Remove
  @Override
public boolean Remove(Data dat) {
  if (dat == null) return false;
  Box<LLNode<Data>> link = headref;
  LLNode<Data> prev = null;
  while (link.Get() != null) {
    LLNode<Data> node = link.Get();
    if (dat.equals(node.Get())) {
      LLNode<Data> next = node.GetNext().Get();
      link.Set(next);                  // il predecessore salta il nodo
      if (next == null) {              // era l'ultimo: la coda diventa il predecessore
        tailref.Set(prev);             // (null se la lista è rimasta vuota)
      }
      size.Decrement();
      return true;
    }
    prev = node;
    link = prev.GetNext();             // il link successivo è quello del nodo corrente
  }
  return false;
}

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // ListFIterator
  protected class ListFIterator implements ForwardIterator<Data> {
    protected MutableForwardIterator<Box<LLNode<Data>>> it = FRefIterator();
    @Override public boolean IsValid() { return it.IsValid(); }
    @Override public void Reset() { it.Reset(); }
    @Override public Data GetCurrent() { return it.GetCurrent().Get().Get(); }
    @Override public void Next() { it.Next(); }
    @Override public Data DataNNext() { Data temp = GetCurrent(); Next(); return temp; }
  }
  // FIterator
  @Override
  public ForwardIterator<Data> FIterator() { return new ListFIterator(); }
  // ListBIterator
  protected class ListBIterator implements BackwardIterator<Data> {
    protected MutableBackwardIterator<Box<LLNode<Data>>> it = BRefIterator();
    @Override public boolean IsValid() { return it.IsValid(); }
    @Override public void Reset() { it.Reset(); }
    @Override public Data GetCurrent() { return it.GetCurrent().Get().Get(); }
    @Override public void Prev() { it.Prev(); }
    @Override public Data DataNPrev() { Data temp = GetCurrent(); Prev(); return temp; }
  }
  // BIterator
  @Override
  public BackwardIterator<Data> BIterator() { return new ListBIterator(); }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetFirst
  @Override
  public Data GetFirst() {
    if (IsEmpty()) throw new IndexOutOfBoundsException("empty chain.");
    return headref.Get().Get();
  }
  // GetLast
  @Override
  public Data GetLast() {
    if (IsEmpty()) throw new IndexOutOfBoundsException("empty chain.");
    return tailref.Get().Get();
  }
  // SubSequence
  @Override
  public T SubSequence(Natural start, Natural end) {
    T sub = Empty();
    if (start == null || end == null || !IsInBound(start) || !IsInBound(end) || start.compareTo(end) > 0) return sub;
    long from = start.ToLong();
    long to = end.ToLong();
    LLNode<Data> node = headref.Get();
    for(long i = 0; i < from; i++) node = node.GetNext().Get();
    for(long i = from; i <= to; i++) {
      LLNode<Data> newNode = new LLNode<Data>(node.Get());
      if(sub.tailref.Get() == null) sub.headref.Set(newNode);
      else sub.tailref.Get().GetNext().Set(newNode);
      sub.tailref.Set(newNode);
      sub.size.Increment();
      node = node.GetNext().Get();
    }
    return sub;
  }
  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

  // AtNRemove
  @Override
  public Data  AtNRemove(Natural pos) {
    long p = ExcIfOutOfBound(pos);
    Box<LLNode<Data>> link = headref;
    LLNode<Data> prev = null;
    for (long i = 0; i < p; i++) {
      prev = link.Get();
      link = prev.GetNext();
  }
    LLNode<Data> node = link.Get();
    Data dat = node.Get();
    LLNode<Data> next = node.GetNext().Get();
    link.Set(next);
    if (next == null) tailref.Set(prev);
    size.Decrement();
    return dat;
  }
  // FirstNRemove
  @Override
  public Data FirstNRemove() {
    if (IsEmpty()) throw new IndexOutOfBoundsException("empty chain.");
    Box<LLNode<Data>> link = headref;
    LLNode<Data> node = link.Get();
    Data dat = node.Get();
    LLNode<Data> next = node.GetNext().Get();
    link.Set(next);
    if (next == null) tailref.Set(null);
    size.Decrement();
    return dat;
  }
  // LastNRemove
  @Override public Data LastNRemove() {
    if (IsEmpty()) throw new IndexOutOfBoundsException("Empty chain");
    return AtNRemove(Natural.Of(size.ToNatural().ToLong() - 1));
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

  // Filter
  @Override
  public boolean Filter(Predicate<Data> fun) {
    if (fun == null) return false;
    boolean removed = false;
    Box<LLNode<Data>> link = headref;
    LLNode<Data> prev = null;
    while (link.Get() != null) {
      if (fun.Apply(link.Get().Get())) {
        prev = link .Get();
        link = prev.GetNext();
      } else {
        LLNode<Data> node = link.Get();
        LLNode<Data> next = node.GetNext().Get();
        link.Set(next);
        if (next == null) tailref.Set(prev);
        size.Decrement();
        removed = true;
      }
    }
    return removed;
  }

}
