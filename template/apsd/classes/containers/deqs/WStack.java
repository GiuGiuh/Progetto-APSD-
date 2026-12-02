package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Stack;

/** Object: Wrapper stack implementation. */
public class WStack<Data> implements Stack<WStack <Data>, Data> {
  // Must implement Stack.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected final List<?, Data> lst;
  protected final List<?, Data> lst;
  // WStack()
  public WStack(){
    this.lst = new VList<>();
  }
  // WStack(List<?, Data> lst)
  public WStack(List<?, Data> lst){
    this.lst = lst;
  }
  // WStack(TraversableContainer<?, Data> con)
  public WStack(TraversableContainer<?, Data> con){
    this.lst = new VList<>(con);
  }
  // WStack(List<?, Data> lst, TraversableContainer<?, Data> con)
  public WStack(List<?, Data> lst, TraversableContainer<?, Data> con){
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
  public WStack<Data> Empty() { return new WStack<Data>( lst.Empty()); }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override 
  public void Clear() { lst.Clear(); }
  /* ************************************************************************ */
  /* Override specific member functions from Stack                            */
  /* ************************************************************************ */

  // Top
  @Override
  public Data Top() { return lst.IsEmpty() ? null : lst.GetLast(); }

  // Pop
  @Override
  public void Pop() { if (!lst.IsEmpty()) { lst.RemoveLast(); } }

  // TopNPop
  @Override
  public Data TopNPop() { return lst.IsEmpty() ? null : lst.LastNRemove(); }

  // SwapTop
  @Override
  public void SwapTop(Data dat) { if (!lst.IsEmpty()) { lst.SetLast(dat); } }
  // TopNSwap
  @Override
  public Data TopNSwap(Data dat) { return lst.IsEmpty() ? null : lst.GetNSetLast(dat); }
  // Push
  @Override
  public void Push(Data dat) { lst.InsertLast(dat); }

}
