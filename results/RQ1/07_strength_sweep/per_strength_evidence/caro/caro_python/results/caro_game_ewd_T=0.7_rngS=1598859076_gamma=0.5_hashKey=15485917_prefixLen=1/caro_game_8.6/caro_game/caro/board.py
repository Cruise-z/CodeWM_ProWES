"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the
game board including its size,cell occupancy,and various utility methods.
"""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a 2D grid initialized with empty cells represented as None.
    It supports checking bounds,cell occupancy,and detecting when the board
    is full. All board operations preserve immutability where relevant
    and provide a safe interface for the game engine.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board instance.
        
        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] 
            for _ in range(size)
        ]

    def size(self) -> int:
        """
        Return the size of the board (width and height).

        Returns:
            The size of the square board
        """
        return self._size

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Determine if a position (row, col) lies within board boundaries.
        
        Args:  
            row: The row coordinate
            col: The column coordinate

        Returns:
            True if position is within board boundaries (inclusive), else false.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """
        Get the Player occupying the cell at a specific location.
        
        Assumes the coordinates (row, col) are valid according to board bounds.
        The caller is expected to ensure coordinates passed here comply with
        Board.in_bounds() checks.
            
        Args:  
            row: The row coordinate
            col: The column coordinate

        Returns:
            The Player occupying the cell (or None if empty)

        Raises:
            IndexError: If the coordinates exceed board boundaries
        """
        return self._grid[row][col]
        
    def is_empty(self, row: int, col: int) -> bool:
        """
        Determine if a specific board cell at a position (row, col) is currently empty.

        Assumes the coordinates (row, col) are valid according to board bounds.
        The caller is expected to ensure coordinates passed here comply with
        Board.in_bounds() checks.
            
        Args:  
            row: The row coordinate
            col: The column coordinate

        Returns:
            True if cell contains no player, i.e., is None.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """
        Place a stone (Player X or O ) at a specific location on the board if it`s free. 

        Assumes the coordinates (row, col) are valid according to board bounds
        (caller ensures in_bounds check) AND that the cell at that position is currently empty
        (caller ensures check with `is_empty()`).

        Modifies the internal state of the grid - this operation is destructive.

         Args:  
            row: The row coordinate
            col: The column coordinate
            player: The player placing the stone ('X' or 'O')
                
       """
        self._grid[row][col] = player
        
    def is_full(self) -> bool:
        """
        Determine if the current board layout has no remaining free cells.

         Returns:
            Boolean indicator if ALL cells are filled (occupied by some player)
         """

        for row in self._grid:
            if any(cell is None for cell in row):
                return False
        return True
        
    def to_matrix(self) -> List[List[Optional[Player]]]:
        """
        Return a deep copy of the internal board representation as list of list.

         This method provides an immutable view of the current board
         that external clients suchas display systems can safely observe
         without affecting actual board mutation.
         
         Any modifications returned don’t reflect back onto the internal state.

         Return:
            Deep copy of the internal board (list[list of players or Nones])
         """

        return [row[:] for row in self._grid]  # shallow copy of rows, then copy each row's contents