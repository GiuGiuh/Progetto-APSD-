package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Concrete list implementation on linked-list. */
public class LLList<Data> extends LLChainBase<LLList<Data>, Data> implements List<LLList<Data>, Data> {
  // Must extend LLChainBase.
  // Must implement List.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // LLList()
  public LLList() {
    super();
  }
  // LLList(TraversableContainer<?, Data> con)
  public LLList(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
  @Override
  public LLList<Data> Empty() {
    return new LLList<>();
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */

  // FIterator
  protected class ListMutFITerator extends ListFIterator implements MutableForwardIterator<Data> {
    @Override public void SetCurrent(Data dat) { it.GetCurrent().Get().Set(dat); }
  }
  @Override
  public MutableForwardIterator<Data> FIterator() {
    return new ListMutFITerator();
  }
  // BIterator
  protected class ListMutBITerator extends ListBIterator implements MutableBackwardIterator<Data> {
    @Override public void SetCurrent(Data dat) { it.GetCurrent().Get().Set(dat); }
  }
  @Override
  public MutableBackwardIterator<Data> BIterator() {
    return new ListMutBITerator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
  @Override public void SetAt(Data dat, Natural pos) {
    long p = ExcIfOutOfBound(pos);
    Box<LLNode<Data>> link  = headref;
    for(long i = 0; i < p; i++) {
      link = link.Get().GetNext();
    }
    link.Get().Set(dat);
  }
  // SetFirst
  @Override
  public void SetFirst(Data dat) {
    if (headref.Get() == null) throw new IndexOutOfBoundsException("empty list");
    headref.Get().Set(dat);
  }
  // SetLast
  @Override
  public void SetLast(Data dat) {
    if (headref.Get() == null) throw new IndexOutOfBoundsException("empty list");
    tailref.Get().Set(dat);
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

  // InsertAt
  @Override
  public void InsertAt(Data dat, Natural pos) {
    if (dat ==null || pos == null) return;
    long p = pos.ToLong();
    if(p > size.ToNatural().ToLong()) throw new IndexOutOfBoundsException("position out of bounds");
    Box<LLNode<Data>> link = headref;
    for(long i = 0; i < p; i++) {
      link = link.Get().GetNext();
    }
    LLNode<Data> node = new LLNode<Data>(dat);
    node.GetNext().Set(link.Get());
    link.Set(node);
    if (node.GetNext().Get() == null) tailref.Set(node);
    size.Increment();
}
  // InsertFirst
  @Override 
  public void InsertFirst(Data dat) {
    if (dat == null) return;
    LLNode<Data> node = new LLNode<>(dat);
    node.GetNext().Set(headref.Get());
    headref.Set(node);
    if(node.GetNext().Get() == null) tailref.Set(node);
    size.Increment();
  }
  // InsertLast
  @Override
  public void InsertLast(Data dat) {
    if (dat == null) return;
    LLNode<Data> node = new LLNode<>(dat);
    if(tailref.Get() == null) {
      headref.Set(node);
    } else {
      tailref.Get().GetNext().Set(node);
    }
    tailref.Set(node);
    size.Increment();
  }

}
