package model;

public interface Board {

  /**
   * Update the board to its next generation or state. This method may modify the
   * internal state of the board
   */
  void updateToNextGeneration();

  /**
   * Reset the board to its initial state.
   */
  void reset();

  /**
   * Get the current step number or generation of the board.
   *
   * @return The current step number or generation.
   */



  /**
   * Get the current list of all elements of the board .
   *
   * @return The current list of all elements.
   */
}
