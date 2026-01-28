package by.glesap.task1.entity;


public record IntArrayData(Integer min, Integer max, Double sum, Float avg) {

  @Override
  public boolean equals(Object obj) {
    if (obj  == null || this.getClass() != obj.getClass()) {
      return false;
    }
      IntArrayData other = (IntArrayData) obj;
      return this.max.equals(other.max) && this.min.equals(other.min)
              && this.sum.equals(other.sum) && this.avg.equals(other.avg);
  }

  @Override
  public int hashCode() {
    int hash = max;
    hash = hash * 31 + min;
    hash = hash * 31 + avg.intValue();
    return hash;
  }
}
