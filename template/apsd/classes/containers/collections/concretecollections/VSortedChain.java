package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.VChainBase;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.ordered.SortedChain;

/** Object: Concrete set implementation via (dynamic circular) vector. */
public class VSortedChain<Data extends Comparable<Data>> extends VChainBase<VSortedChain<Data>, Data> implements SortedChain<VSortedChain<Data>, Data> {
  // Must extend VChainBase.
  // Must implement SortedChain.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // VSortedChain()
  public VSortedChain() {
    super();
  }
  // VSortedChain(TraversableContainer<?, Data> con)
  public VSortedChain(TraversableContainer<?, Data> con) {
    super();
    con.TraverseForward(dat -> { Insert(dat); return false; });
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
  @Override
  public VSortedChain<Data> Empty() { return new VSortedChain<Data>(); }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableContainer              */
  /* ************************************************************************ */

  // Insert
  @Override public boolean Insert(Data dat) {
    if (dat == null) return false;
    long lo = 0;
    long hi = vec.Size().ToLong();
    while(lo < hi) {
      long mid = (lo + hi) / 2;
      if (vec.GetAt(Natural.Of(mid)).compareTo(dat) < 0) lo = mid + 1;
      else hi = mid;
    }
    vec.InsertAt(dat, Natural.Of(lo));
    return true;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Chain                            */
  /* ************************************************************************ */

  // InsertIfAbsent
  @Override 
  public boolean InsertIfAbsent(Data dat) {
    if (dat == null) return false;
    long lo = 0;
    long hi = vec.Size().ToLong();
    while(lo < hi) {
      long mid = (lo + hi) / 2;
      if( vec.GetAt(Natural.Of(mid)).compareTo(dat) < 0) lo = mid + 1;
      else hi = mid;
    }
    if (lo < vec.Size().ToLong() && vec.GetAt(Natural.Of(lo)).compareTo(dat) == 0) return false;
    vec.InsertAt(dat, Natural.Of(lo));
    return true;
  }
  // RemoveOccurrences
  @Override
  public void RemoveOccurrences(Data dat) {
    if (dat == null) return;
    long lo = 0, hi = vec.Size().ToLong();
    while (lo < hi) {
      long mid = (lo + hi) / 2;
      if (vec.GetAt(Natural.Of(mid)).compareTo(dat) < 0) lo = mid + 1;
      else hi = mid;
    }
    while (lo < vec.Size().ToLong() && vec.GetAt(Natural.Of(lo)).compareTo(dat) == 0) {
      vec.AtNRemove(Natural.Of(lo));                      
    }
  }

}
