"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the game
board, including checking bounds,cell occupancy,and detecting when the
board is full. It also implements methods for accessing and manipulating
the board's contents.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board with methods for managing stone placements."""

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of the specified size.
        
        Args:
            size: The dimension of the square board (must be >= 1). Defaults to 15.
            
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within board boundaries.
        
        Args:
            row: The row index to check.
            col: The column index to check.
            
        Returns:
            True if coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific location on the board.
        
        Assumes the coordinates are valid (within board boundaries).
        For boundary checks see `in_bounds`.
        
        Args:
            row: The row index.
            col: The column index.
            
        Returns:
            The player at that position (Player X or O),or None if empty
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific location is currently unoccupied.
        
        Assumes the coordinates are valid( within board boundaries).
        For boundary checks see `in_bounds`.
        
        Args:
            row: The row index.
            col: The column index.
            
        Returns:
            True if cell is not occupied (None), else false.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific location on the.board to a particular player.

        Assumes the coordinates are valid( within board boundaries) AND 
        empty (already validated).For validation checks see `is_valid_move` 
        method in caro.game.CaroGame
        
        Args:
            row: The row index.
            col: The column index.
            player: The player ('X' or 'O')to set.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the grid are filled with stones.
         
        Returns:
            Trueniffallcellsareoccupied(elsereturnFalse).
        """
        for row in self.grid:
            if any(cell is None for cell in row):
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.
         
        Useful for observers wanting access to the current board state
        without modifying the underlying data structure.
         
        Returns:
            Deep copy of the internal board (size-by-size list of list of players or Nones).         
        """
        return [row[:] for row in self.grid]