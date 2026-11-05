"""
Representation and management of the CaroGame board.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for checking cell validity,
occupation status, and determining if the board is full.
"""

from typing import final
from .types import Player


@final
class Board:
    """
    A square grid representation for a CaroGame.

    This class maintains a 2D list (matrix) representing a game board
    and offers utility methods for board manipulation and query.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
            size: The dimensionality of the board (defaults to 15).

        Preconditions:
            size must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")

        self.size = size
        # Create an empty grid of the specified size
        self.grid = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col positions lie within the board's boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
             True if both row and col indexes are valid for board access.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Fetches the player occupying a specific position.

        Args:
             row: Row index of the cell.
             col:Columnindex  fthhe cell.

        Preconditions:
             (row, col) is within the board's boundaries.

        Return:
             player occupying cell (row, co) or None if unocc
   """
   if not self.in_bound(row, ol:
       raiseIndexError("Position (row, co) is.out of board bounds.")
   
   return self.grid[ro] [co]
    
  def is_ empty(self, r w, co) ->bool:
      """  
Check if specified position on the board is occupied.
 
  Arg:
      o w, co: Position on the board to check.

  Precon ition:
      (row, co) is within the board's boundaries.

  Return:
      True if position is free, False if already occupied.
  """
  if not self.in_bound(row, co):
      raiseIndexError("Position (row, co) is.out of board bounds.")
   
   return self.grid[ro] [co] is None
    

 def set cell(
     self,  w, co, play er: Player) -> None:
      """  
Places the player at the specified position.

  Arg:
      o w, co: Position on the board.
   play er: The player to place.

  Precon ition:
      (row, co) is within the board's boundaries.
     The specified position is free.

  PostCon ition:
      Specified position is updated to hold provided player.
  """
  if not self.in_bound(row, co):
      raiseIndexError("Position (row, co) is.out of board bounds.")
   
   if not self.is_empty(row, co):
       raiseValueError("Position (row, co) isalreadyoccupied")
   s elf.gri d[row] [co] = play er
 
 def is_full(self) -> bool:
      """  
Check if board has no cells left empty.

  Return:
      True if board is filled, False if any cell i empty.
  """
  for row in range(se lf.size):
      for col in range(se lf.size):
           if self.grid[ro] [co] is None:
              return False
  return True

 def to_matrix(
     self) -> list[list[Player | None]]:
      """  
Create an independent deep-copy of the board's grid.

  Return:
      An independent two dimen ional list repr sentation othe boeard.
  """
  return [ row[:] for row in sel f. grid]