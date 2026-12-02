package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic circular vector base implementation. */
abstract public class DynCircularVectorBase<T extends DynCircularVectorBase<T, Data>, Data> extends CircularVectorBase<T, Data> implements DynVector<T, Data> {
  // Must extend CircularVectorBase.
  // Must implement DynVector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected long size = 0L;
  protected long size = 0L;
  // DynCircularVectorBase()
  protected DynCircularVectorBase() {
    super();
  }
  // DynCircularVectorBase(Natural inicapacity)
  protected DynCircularVectorBase(Natural inicapacity) {
    super(inicapacity);
  }
  // DynCircularVectorBase(TraversableContainer<?, Data> con)
  protected DynCircularVectorBase(TraversableContainer<?, Data> con) {
    super(con);
    size = con.Size().ToLong();
  }

  /* ************************************************************************ */
  /* Specific member functions of DynCircularVectorBase                       */
  /* ************************************************************************ */

  // ArrayAlloc
  @Override 
  protected void ArrayAlloc(Natural newcap) {
    super.ArrayAlloc(newcap);
    if (size > arr.length) size = arr.length;

  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() {
    return Natural.Of(size);
  }


  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear() {
    super.Clear();
    size = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Realloc
  @Override
  public void Realloc(Natural newcap){
    Data[] old = arr;
    long oldstart = start;
    long keep = Math.min(size, newcap.ToLong());
    ArrayAlloc(newcap);
    for(long i = 0 ; i < keep; i++) {
      arr[(int) i] = old[(int) ((oldstart + i) % old.length)];
    }
    size = keep;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

  // Expand
  @Override
  public void Expand(Natural num) {
    if (num == null) return;
    long newSize = size + num.ToLong();
    if (newSize > Capacity().ToLong()) {
      Grow(num);              
    }
    size = newSize;
}
  
  // Reduce
  @Override
  public void Reduce(Natural num) {
    if (num == null) return;
    long n = Math.min(num.ToLong(), size);
    long newSize = size - n;
    for(long i = newSize; i < size; i++) {
      arr[(int) ((start + i) % arr.length)] = null;
    }
    size = newSize;
    if (Capacity().ToLong() >= size * THRESHOLD_FACTOR) {
      Shrink();
    }
  }

}
