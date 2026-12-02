package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.DynCircularVector;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.DynVector;
import apsd.interfaces.traits.Predicate;

/** Object: Abstract list base implementation on (dynamic circular) vector. */
abstract public class VChainBase<T extends VChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected DynVector<?, Data> vec = new DynCircularVector<>();
  protected DynVector<?, Data> vec = new DynCircularVector<Data>();
  // VChainBase()
  public VChainBase() {
    
  }
  // VChainBase(TraversableContainer<?, Data> con)
  public VChainBase(TraversableContainer<?, Data> con) {
    this.vec = new DynCircularVector<Data>(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() {
    return this.vec.Size();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear() {
    vec.Clear();
  }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // FIterator
  @Override
  public ForwardIterator<Data> FIterator() {
    return vec.FIterator();
  }

  // BIterator
  @Override
  public BackwardIterator<Data> BIterator() {
    return vec.BIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetAt
  @Override
  public Data GetAt(Natural index) {
    return vec.GetAt(index);
  }
  // SubSequence
  @Override
  public T SubSequence(Natural start, Natural end) {
    T sub = Empty();
    sub.vec = vec.SubSequence(start, end);
    return sub;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

  // AtNRemove
  @Override public Data AtNRemove(Natural pos) {
    return vec.AtNRemove(pos);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

  // Filter
  @Override
  public boolean Filter(Predicate<Data> fun) {
    if (fun == null) return false;
    MutableForwardIterator<Data> reader = vec.FIterator();
    MutableForwardIterator<Data> writer = vec.FIterator();
    long removed = 0;
    while(reader.IsValid()) {
      Data dat = reader.GetCurrent();
      if( fun.Apply(dat)) {
        writer.SetCurrent(dat);
        writer.Next();
      } else {
        removed++;
      }
      reader.Next();
    }
    if (removed > 0) vec.Reduce(Natural.Of(removed));
    return removed > 0;
  }

}
