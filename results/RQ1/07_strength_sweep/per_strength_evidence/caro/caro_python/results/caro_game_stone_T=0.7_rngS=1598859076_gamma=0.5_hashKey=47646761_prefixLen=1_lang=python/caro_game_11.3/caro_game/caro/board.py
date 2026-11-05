"""
Board representation and management for the CaroGame.

This module provides the Board class which encapsulates the
grid-based state of the CaroGame, including cell management,
boundary checks, and game-ending conditions.
"""

from typing import final
from . types import Player


@final
class Board:
    """
    Representation of the CaroGameboard.

    A square grid of fixed-size where each cell can either be
    None (empty) or hold a Player (stone).
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.

        Args:
            size: The dimension of the board (defaults to 15).

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self._size = size
        # Create empty grid with None for each position
        self._grid = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col correspond to an valid cell on the board.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
             True if both row and colare witihn [0, self._size), Falseotherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """
        Fetches the occupant of the specified position.

        Requires the indices are valid (checked via in_bounds).
        
        Args:
            	row: Row index of the cell.
             col:Columnindexoft cell.

        Return:
             player occupying cell or None ifempty.
        """
         # Pre condition: caller must ensure in_bounds(row, col)
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
         Check if specified position is free ofanystone.

        Requires the indices are valid (checked via in_bounds).
        
       Args:
            	row: Row index of the cell.
             col:Columnindexoft cell.

        Return:
             Trueifcellis None, Falseotherwise.
        """
         # Pre condition: caller must ensure in_bounds(row, col)
        return self._grid[row][col] is None

    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
         Placea stone of given playertor specified position.

        Requires the indices are valid andcellisempty (checked via in_boundsand is_empty calls).
        
       Args:
            	row: Row index of the cell.
             col:Columnindexoft cell.
             player: Player who places the stonere.

        Return:
             None
       Raises:
             ValueError: Ifcellis notin-bounds or already occupied.
        """
         # Pre condition: caller must ensure in_bounds(row, col) and is_empty(row, col)
        self._grid[row][col] = player

    
    def is_full(self) -> bool:
        """
         Check if board has no emptycellexclusively.

        Return:
              True if nonenodesleft, Falseotherwise.
        """
         # Scan the whole board to check if any cell is None
        for row in range(self._size):
           for col in range (self._size):
		       if self._grid[row] [ col ] is None:
			       return False
		return True

   
    def to_matrix(self) -> list[list[Player | None]]:
        """
         Produce a shallowcopyof the internal grid.

        Return:
              New list-of-list representing currentstate of board.
        """
         # Create new list containing copies ot rows and inner lists
		return [ row[:] for row in  self._  Grid]