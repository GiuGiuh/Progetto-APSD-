package apsd.classes.containers.collections.abstractcollections.bases;

import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.OrderedSet;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Abstract wrapper set base implementation via chain. */
abstract public class WOrderedSetBase<T extends WOrderedSetBase<T, Data, Chn>, Data extends Comparable<Data>, Chn extends SortedChain<?, Data>> extends WSetBase<T, Data, Chn> implements OrderedSet<T, Data> {
  // Must extend WSetBase.
  // Must implement OrderedSet.
  // T must have a recursive bound.
  // Data must extend Comparable.
  // Chn must extend SortedChain.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // WOrderedSetBase()
  public WOrderedSetBase(){
    super();
  }
  // WOrderedSetBase(TraversableContainer<?, Data> con)
  public WOrderedSetBase(TraversableContainer<?, Data> con){
    super(con);
  }
  // WOrderedSetBase(Chn chn, TraversableContainer<?, Data> con)
  public WOrderedSetBase(Chn chn, TraversableContainer<?, Data> con){
    super(chn, con);
  }

  /* ************************************************************************ */
  /* Specific member functions of WOrderedSetBase                             */
  /* ************************************************************************ */

  // IsEqual
  public boolean IsEqual(WOrderedSetBase<?, Data, Chn> set){
    if (set == null) return false;
    if (!Size().equals(set.Size())) return false;
    return chn.IsEqual(set.chn);
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSet                       */
  /* ************************************************************************ */

  // Min
  @Override
  public Data Min() { return chn.Min(); }
  // RemoveMin
  @Override
  public void RemoveMin() { chn.RemoveMin(); }
  // MinNRemove
  @Override
  public Data MinNRemove() { return chn.MinNRemove(); }
  // Max
  @Override
  public Data Max() { return chn.Max(); }
  // RemoveMax
  @Override
  public void RemoveMax() { chn.RemoveMax(); }
  // MaxNRemove
  @Override
  public Data MaxNRemove() { return chn.MaxNRemove(); }
  // Predecessor
  @Override
  public Data Predecessor(Data data) { return chn.Predecessor(data); }
  // RemovePredecessor
  @Override
  public void RemovePredecessor(Data data) { chn.RemovePredecessor(data); } 
  // PredecessorNRemove
  @Override
  public Data PredecessorNRemove(Data data) { return chn.PredecessorNRemove(data); }
  // Successor
  @Override
  public Data Successor(Data data) { return chn.Successor(data); }
  // RemoveSuccessor
  @Override
  public void RemoveSuccessor(Data data) { chn.RemoveSuccessor(data); }
  // SuccessorNRemove
  @Override
  public Data SuccessorNRemove(Data data) { return chn.SuccessorNRemove(data); }

}
