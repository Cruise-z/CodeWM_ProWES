"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the
game board including its size,cell contents, and related operations
such as bounds checking,cell occupancy queries, and board status.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a rectangular grid (size x size) where each cell can contain
    a.Player or remain unoccupied (None). It supports bounds checking, 
    occupancy queries, and detecting when all cells are filled.

    Args:
        size (int): The dimension of the square board (size x size). Must be >= 1.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize an empty board of the given size.
        
        Args:
            size (int): The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] 
            for _ in range(size)
        ] 

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if a position (row, col) lies within the board boundaries.
        
        Args:
            row (int): The row index to check.
            col (int): The column index to check.
            
        Returns:
            bool: True if row and col are valid indices for the grid, otherwise false.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Retrieve the Player occupying the specified position on the board.
        
        Assumes that (row, col) are valid indices; callers must ensure 
        these positions are valid before invoking the method
        
        Args:  
            row(int): The row index of the cell
            col(int): The column index of the cell
            
        Returns:
            The Player at that location if it occupies any cell,
             or else `None`.
        """
        return self.grid[row][col]
        
    def is_empty(self, row: int, col: int) -> bool:
        """
        Determine if a specified position on the board is currently unoccupied.
        
        Assumes that (row, col) are valid indices; callers must ensure 
        these positions are valid before invoking the method
        
        Args:  
            row(int): The row index of the cell
            col(int): The column index of the cell
            
        Returns:
            bool: True if cell contains no player (is None), else false.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Place a stone (player) on the specified position on the board.
        
        Assumes that (row, col) are valid indices; callers must ensure 
        these positions are valid before invoking the method and also ensure
        they correspond to empty slots or risk unexpected overwrite behavior.

        Modifies the internal state of the grid accordingly.
            
        Args:  
            row(int): The row index of the cell
            col(int): The column index of the cell
            player(Player): The player ('X' or 'O') whose mark goes into that cell
        """
        self.grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Determine if all cells in the grid are filled with stones.
         
        Iterates over all cells to look for empty spaces. Efficient implementation 
        avoids constructing intermediate data to minimize resource use.

         Returns:
             True if ALL cells are non-empty(None), else false.
        """
        for row in range(self.size):
            if any(cell is None for cell in self.grid[row]):
                return False
        return True
        
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Provide an immutable copy of the internal board representation.
         
        Useful for observers of the state such as UI components that need 
          to visualize or analyze board states without modifying the real game.

         Return:
              A deep copy of the internal board's grid (list[list]) representing
              current player occupation. 
              Changes to returned list will not affect the internal state.
        """
        return [sub_row.copy() for sub_row in self.grid]