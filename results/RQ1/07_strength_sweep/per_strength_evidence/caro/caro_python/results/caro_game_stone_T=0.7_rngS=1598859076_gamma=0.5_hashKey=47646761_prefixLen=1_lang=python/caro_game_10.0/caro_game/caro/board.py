"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players or None, implementing bounds checking, cell manipulation,
and full-board detection. It is part of the publicAPI and is exported
by caro/__init__.py. It must not import from engine or entrypoint modules.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square grid representation for the CaroGame.
    
    The board is size x size with cells initialized to None,
    indicating empty positions. It tracks occupancy and supports
    basic board queries and updates.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        # Initialize grid with None (indicating empty positions)
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if position (row, col) is within board bounds.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if (row, col) is within the board dimensions.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Return the player at position (row, col) or None if unoccupied.
        
        Requires: (row, col) must be in bounds.
        This method does not perform bound checking.
        Call ``in_bounds(row, col)`` before invoking this to ensure correctness.
        
        Args:
            row (int): Row index of the cell to query.
            col (int): Column index of the cell to query.
            
        Returns:
            Player | None: The player occupying that cell or None if not occupied.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if position (row, col) is empty (None).
        
        Requires: (row, col) must be in bounds.
        This method does not perform bound checking.
        Call ``in_bounds(row, col)`` before invoking this to ensure correctness.
        
        Args:
            row (int): Row index of the cell to check.
            col (int): Column index of the cell to check.
            
        Returns:
            bool: True if position (row, col) is occupied; False if not.
        """
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Assign player to position (row, col).
        
        Requires: (row, col) is in bounds and current content is None.
        This method does not perform validation.
        Call ``in_bounds(row, col)`` and  ``is_empty(row, col)``
        before invoking this to ensure correctness.
        Modifies the internal grid state.
        This method mutates ``this``.
        After calling this, ``get_cell(row, col) is player``
        
        Args:
             row (int): Row index of the cell where player will be placed.
             col (int): Column index of the cell where player will be placed.
             player (Player) : the player to place at (row, col).

         Returns:
             None
       """        
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Check if board has no cells available for new placements.
        This is true equivalent to having all positions filled.
        This check is performed by searching for a None value in the grid.
        If no None value is present, then the board is completely full.
        This method is useful for detecting draw conditions.
        This method does not require bounds or validity checks.
        This method does not alter internal grid state.

        Args:
             None
            
        Return:
             bool: True if board is completely full, False if any cell is still vacant.
        """
        for row in range(self.size):
           for col in range(self.size):
               if self.grid[row][col] is None:
                  return False
               
        return True
    
    def to_matrix(self) -> List[List['Player | None']]:
       """"
       
       Return a shallow deep-copy of the board's internal grid.
       
       Returns:
           List[List[Player | None]]: Copy of the board's grid representation.
           The returned list can safely contain modifications that do not affect
           ``this``. However, individual list elements refer to same Player object
           instances as in the internal grid, so mutation within these nested lists
           could have side-effects (but not expected to occur in practice).
       """  
       
       # Create new list to avoid external modification affecting internal grid
       result = [[None for _ in range(self.size)] for _ in range(self.size)]
       for row in range(self.size):
           for col in range(self.size):
               result[row][col] =self.grid[row ][col]
       return result