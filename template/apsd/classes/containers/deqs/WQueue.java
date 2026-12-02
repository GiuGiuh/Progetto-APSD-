package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Queue;

/** Object: Wrapper lstue implementation. */
public class WQueue<Data> implements Queue<WQueue <Data>, Data> {
  // Must implement Queue.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected final List<?, Data> lst;
  protected final List<?, Data> lst;
  // WQueue()
  public WQueue(){
    this.lst = new VList<>();
  }
  // WQueue(List<?, Data> lst)
  public WQueue(List<?, Data> lst){
    this.lst = lst;
  }
  // WQueue(TraversableContainer<?, Data> con)
  public WQueue(TraversableContainer<?, Data> con){
    this.lst = new VList<>(con);
  }
  // WQueue(List<?, Data> lst, TraversableContainer<?, Data> con)
  public WQueue(List<?, Data> lst, TraversableContainer<?, Data> con){
    this.lst = lst;
    con.TraverseForward(dat -> { lst.InsertLast(dat); return false; });
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() { return lst.Size(); }
  // Empty
  @Override
  public WQueue<Data> Empty() { return new WQueue<Data>( lst.Empty()); }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override 
  public void Clear() { lst.Clear(); }

  /* ************************************************************************ */
  /* Override specific member functions from Queue                            */
  /* ************************************************************************ */

  // Head
  @Override
  public Data Head() { return lst.IsEmpty() ? null : lst.GetFirst(); }

  // Dequeue
  @Override
  public void Dequeue() { if (!lst.IsEmpty()) { lst.RemoveFirst(); } }

  // HeadNDequeue
  @Override
  public Data HeadNDequeue() { return lst.IsEmpty() ? null : lst.FirstNRemove(); }

  // Enqueue
  @Override
  public void Enqueue(Data dat) { lst.InsertLast(dat); }

}
