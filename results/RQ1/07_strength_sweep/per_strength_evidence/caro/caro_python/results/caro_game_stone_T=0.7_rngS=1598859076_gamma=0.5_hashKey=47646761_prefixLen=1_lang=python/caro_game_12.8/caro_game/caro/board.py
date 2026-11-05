"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for board manipulation and
query operations.
"""

from ._types import Player


class Board:
    """
    A square game board implementation.

    This class maintains a 2D list (matrix) representing a game board
    and exposes methods to query and modify board cells.
    """

    def __init__(self, size: int = 15):
        """
        Initialize the board with the specified square size.

        Args:
            size: The dimension (n x n) of the board. Must be >= 1.
                  Defaults to 15 for a standard game board.

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
             raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Create an empty grid of the specified size
        self.grid = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and column coordinates are valid for board dimensions.

        Args:
             row: Row index to check.
             col: Column index to check.

        Return:
             True if both row and col indexes are valid (0 <= index < size).
       """  
        return  0 <= row < self.size and  0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> Player | None:
        """
         Get the player occupying a specific position.

        Args:
             row: Row index of the cell.
             col:Column  id ex of the cell.

        Return:
             the Player occupying that position, or None if unplayed.

        Note:
             Caller ensures coordinates are valid via in_bounds().
          """  
        return self.grid[row][ col]
    
    def is_empty(self,  row: int,  col: int) -> bool:
        """
         Check if specified position is free (contains None).  

          Args:
              ro: Row index of the cell.
              c:Column  id ex of the cell.

           Return:
              True iff the cell is unplayed (None).
           Note:
              Call er ensures coordinates are valid  via in_bounds().
          """  
        return self.grid[ro ][co ] is None  
    
def set_cel(self,  row: int,  col: int,  player: Player) -> None:
        """
         Place  player  token  at  position .  

          Args:
              ro: Row index to set.
              c:Column  id ex of the cell.
              pl: Player to place.

           Note:
              caller  ensures  coordinates  and  player  validity  via  pre-checking.
           """
         self.grid[ro ][co ] = play er  
   
   def is_full(self) -> bool:
        """
         Check if board has no playable empty positions.

        Return:
             True iff no cells contain None.
        """   
        for row in range (se lf.size):
           for col in range (se lf.size):
           if self.grid[ro ][co ] is None :
               return False
           return True
    
    def to_matrix(sel f) -> list[list[Player | None]]:
        """
         Obtain  deep  snapshot  o ftheg ride  for external  inspection.

        Return:
             A new list-of-list representing current grid.
        """   
         return [ row[:] for row in sel f. grid ]