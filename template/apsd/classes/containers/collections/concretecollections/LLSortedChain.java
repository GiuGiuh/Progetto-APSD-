package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;
import apsd.interfaces.containers.iterators.ForwardIterator;

/** Object: Concrete sorted chain implementation on linked-list. */
public class LLSortedChain<Data extends Comparable<Data>> extends LLChainBase<LLSortedChain<Data>, Data> implements SortedChain<LLSortedChain<Data>, Data> {
  // Must extend LLChainBase.
  // Must implement SortedChain.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // LLSortedChain()
  public LLSortedChain() {
    super();
  }

  // LLSortedChain(LLSortedChain<Data> chn)
  public LLSortedChain(LLSortedChain<Data> chn) {
    super(chn);
  }

  // LLSortedChain(TraversableContainer<?, Data> con)
  public LLSortedChain(TraversableContainer<?, Data> con) {
    super();
    con.TraverseForward(dat -> { Insert(dat); return false; });
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
  @Override 
  public LLSortedChain<Data> Empty() { return new LLSortedChain<Data>(); }


  /* ************************************************************************ */
  /* Specific member functions of LLSortedChain                               */
  /* ************************************************************************ */

  // PredFind
  protected LLNode<Data> PredFind(Data dat) {
    LLNode<Data> pred = null;
    LLNode<Data> cur = headref.Get();
    while( cur!=null && cur.Get().compareTo(dat) < 0) {
      pred = cur;
      cur = cur.GetNext().Get();
    }
    return pred;
  }
  // PredPredFind
  protected LLNode<Data> PredPredFind(Data dat) {
    LLNode<Data> predpred = null; 
    LLNode<Data> pred = null;
    LLNode<Data> cur = headref.Get();
    while(cur != null && cur.Get().compareTo(dat) < 0) {
      predpred = pred;
      pred = cur;
      cur = cur.GetNext().Get();
    }
    return predpred;
  }
  // PredSuccFind
  protected LLNode<Data> PredSuccFind(Data dat) {
    LLNode<Data> pred = null;
    LLNode<Data> cur = headref.Get();
    while(cur != null && cur.Get().compareTo(dat) <= 0) {
      pred = cur;
      cur = cur.GetNext().Get();
    }
    return pred;
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

  // Insert
  @Override
  public boolean Insert(Data dat) {
    if (dat == null) return false;
    Box<LLNode<Data>> link = headref;
    while(link.Get() != null && link.Get().Get().compareTo(dat) < 0) { 
      link = link.Get().GetNext();
    }
    LLNode<Data> node = new LLNode<Data>(dat);
    node.GetNext().Set(link.Get());
    link.Set(node);
    if (node.GetNext().Get() == null) tailref.Set(node);
    size.Increment();
    return true;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

  // Remove
  @Override
  public boolean Remove(Data dat) {
    if(dat == null) return false;
    Box<LLNode<Data>> link = headref;
    LLNode<Data> prev = null;
    while(link.Get() != null && link.Get().Get().compareTo(dat) < 0) {
      prev = link.Get();
      link = link.Get().GetNext();
  }
    if(link.Get() == null || link.Get().Get().compareTo(dat) != 0) return false;
    LLNode<Data> next = link.Get().GetNext().Get();
    link.Set(next);
    if(next == null) tailref.Set(prev);
    size.Decrement();
    return true;
  }
  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // Search
  @Override 
  public Natural Search(Data dat) {
    if (dat == null) return null;
    ForwardIterator<Data> it = FIterator();
    long index = 0;
    while(it.IsValid()) {
      int cmp = it.GetCurrent().compareTo(dat);
      if (cmp == 0) return Natural.Of(index);
      if (cmp > 0) return null;
      index++;
      it.Next();
  }
  return null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from SortedSequence                   */
  /* ************************************************************************ */

  // SearchPredecessor
  @Override
  public Natural SearchPredecessor(Data dat) {
    if (dat == null) return null;
    ForwardIterator<Data> it = FIterator();
    long index = 0;
    long found = -1;
    while(it.IsValid() && it.GetCurrent().compareTo(dat) < 0) {
      found = index;
      index++;
      it.Next();
    }
    return found < 0 ? null : Natural.Of(found);
  }
  // SearchSuccessor
  @Override
  public Natural SearchSuccessor(Data dat) {
    if (dat == null) return null;
    long index = 0;
    ForwardIterator<Data> it = FIterator();
    while(it.IsValid()) {
      if(it.GetCurrent().compareTo(dat) > 0) return Natural.Of(index);
      index++;
      it.Next();
    }
    return null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSet                       */
  /* ************************************************************************ */

  // Predecessor
  @Override
  public Data Predecessor(Data dat) {
    if (dat == null) return null;
    LLNode<Data> pred = PredFind(dat);
    return (pred == null) ? null : pred.Get();
  }
  // RemovePredecessor
  @Override
  public void RemovePredecessor(Data dat) {
    PredecessorNRemove(dat);
  }
  // PredecessorNRemove
  @Override
  public Data PredecessorNRemove(Data dat) {
    if (dat == null) return null;
    LLNode<Data> pred = PredFind(dat);
    if (pred == null) return null;               // nessun predecessore
    LLNode<Data> predpred = PredPredFind(dat);   // null qui significa che pred è la testa
    LLNode<Data> next = pred.GetNext().Get();
    if (predpred == null) headref.Set(next);
    else predpred.GetNext().Set(next);
    if (next == null) tailref.Set(predpred);
    size.Decrement();
    return pred.Get();
  }
  // Successor
  @Override
  public Data Successor(Data dat) {
    if (dat == null) return null;
    LLNode<Data> pred = PredSuccFind(dat);
    LLNode<Data> succ = (pred == null) ? headref.Get() : pred.GetNext().Get();
    return succ == null ? null : succ.Get();
  }
 
  // RemoveSuccessor
  @Override
  public void RemoveSuccessor(Data dat) {
    SuccessorNRemove(dat);
  }
  // SuccessorNRemove
  @Override
  public Data SuccessorNRemove(Data dat) {
    if (dat == null) return null;
    LLNode<Data> pred = PredSuccFind(dat);
    LLNode<Data> succ = (pred == null) ? headref.Get() : pred.GetNext().Get();
    if (succ == null) return null;               // nessun successore
    LLNode<Data> next = succ.GetNext().Get();
    if (pred == null) headref.Set(next);
    else pred.GetNext().Set(next);
    if (next == null) tailref.Set(pred);
    size.Decrement();
    return succ.Get();
}


  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */

  // InsertIfAbsent
  @Override 
  public boolean InsertIfAbsent(Data dat) {
    if (dat == null || Search(dat) != null) return false;
    return Insert(dat);
  }
  // RemoveOccurrences
  @Override
  public void RemoveOccurrences(Data dat) {
    if (dat == null) return;
    while(Remove(dat)) {}
  }

}
