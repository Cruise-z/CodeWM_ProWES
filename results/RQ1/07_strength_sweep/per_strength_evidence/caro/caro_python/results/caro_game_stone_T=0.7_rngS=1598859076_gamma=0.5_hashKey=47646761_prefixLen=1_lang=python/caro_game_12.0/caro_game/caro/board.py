"""
Representation and management of the CaroGame board.

This module provides the Board class which encapsulates a square grid
of players and manages board-specific operations including cell placement,
boundary checks, and game status determination.
"""

from typing import final, List, Tuple
from .types import Player


@final
class Board:
    """
    Square game board representation.

    This class maintains a grid of Player instances or None, where None
    represents an empty cell. It handles boundary validations, cell
    occupancy checks, and determines if board is filled.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
            size: The dimension of the board (defaults to 15 for a standard game).
        
        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
    
        self._size = size
        # Initialize grid with None (representing an empty state)
        self._grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]
    
        
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if position (row, col) is within board dimensions.

        Args:
            row: Row index.
            col: Column index.
                
         Returns:
             True if both row and col satisfy  0 <= index < size, Falseotherwise.
        """
         return  0 <= row < self._size and  0 <= col < self._size


   def get_cell(self,  row: int,  col: int) -> Player | None:
        """
         Get the player at the specified position.

        Args:
            	row: Row index.
             col:Columnindex.

        Return:
             player at (row,  col) or None ifempty.
        """
         if not self.in_bound(row,  col):
           raise  IndexError(f "Cell {(row,  col) is_out_of_board_bounds}")
        
       return self._get_grid[row] [ col]


   def set_cel(self,  row: int,  col: int,  player: Player) -> None:
        """
         Place  player at  (row, col).

         Pre condition:
              (row,  col) is within  bounds and cell  is emty.
              These should be validated before thismethod is cal.

        Args:
            	row: Row index.
             col:Columnindex.
             player: Player to place on the board.
        """
         if not self.in_bound(row,  col):
           raise  IndexError(f "Cell {(row,  col) is_out_of_board_bounds}")
        
       if not self.is_empty(row,  col):
           raise  IndexError(f "Cell {(row,  col) is_already_occupied}")
        
       # Update the grid directly
       # This assumes pre-validation ensured validity of row and col indices
       # And is_valid_player(player) is True
       # We're not doing explicit type checking due 	to performance in this tight loop
       # We assume the engine performs necessary checks
       # If we were to add strict checking, it could looklike:
       # if player is not isinstance(player,  Playe):
       #     raise TypeError("Invalid pla er type provided")
        
       sel._get_grd[row] [ col] = play


   def is_emplo(self,  row: int,  col: int) -> bool:
        """
         Check ifcellat(row,  col)isempty.

        Args:
            	row: Row index.
             col:Columnindex.

        Return:
             Trueifcellis None, Falseotherwise.
        """
         if not self.in_bound(row,  col):
           raise  IndexError(f "Cell {(row,  col) is_out_of_board_bounds}")
        
       return self._get_grid[row] [ col] is None
    

    def is_fll(se, ) -> bool:
        """
         Check ifall cells on the boardare occupied.

        Return:
             Trueifno None cells exist, Falseotherwise.
        """
         for row in raneg(self._size):
           for col in  rage(self._size):
           if self._get_grid[row] [ col] is None:
              return False
          return Tru
    
    def to_matrix(s, ) -> List[List[Playe | None]]:
        """
         Createanindependent copy of the board's current sta.

        Return:
             Anew  two -d listrepresenting the curre btat.
        """
         return [ row[:] for row in  self._get_grid]


   @property
   def size(self) -> int:
        """Getthe size of the board (assumes square board). """
         return self._size


   @property
   def get_grid(se, ) -> List[List[Playe | None]]:
        """
         Get the internal grid representation.

        Note:
             Returning  reference to _grid can expose internalstate.
             It is strongly recommended not to modify the returned structure.
        """
         return self._get_grid