package apsd.classes.containers.sequences.abstractbases;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic linear vector base implementation. */
abstract public class DynLinearVectorBase<T extends DynLinearVectorBase<T, Data>, Data> extends LinearVectorBase<T, Data> implements DynVector<T, Data> {
  // Must extend LinearVectorBase.
  // Must implement DynVector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected long size = 0L;
  protected long size = 0L;
  // DynLinearVectorBase()
  protected DynLinearVectorBase() {
    super();
  }
  // DynLinearVectorBase(Natural inicapacity)
  protected DynLinearVectorBase(Natural inicapacity) {
    super(inicapacity);
  }
  // DynLinearVectorBase(TraversableContainer<?, Data> con)
  protected DynLinearVectorBase(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Specific member functions of DynLinearVectorBase                         */
  /* ************************************************************************ */

  // ArrayAlloc
  @Override 
  protected void ArrayAlloc(Natural newCap) {
    super.ArrayAlloc(newCap);
    if (size > arr.length) size = arr.length;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() {
    return new Natural(size);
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
  public void Realloc(Natural newCap){
    super.Realloc(newCap);
    size = Math.min(size, newCap.ToLong());
  }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

  // Expand
  @Override 
  public void Expand(Natural num) {
    if (num == null) return;
    long newSize = size + num.ToLong();
    if(newSize > Capacity().ToLong()) {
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
      arr[(int) i] = null;
    }
    size = newSize;
    if(Capacity().ToLong() > size * THRESHOLD_FACTOR) {
      Shrink();
    }
  }
}
