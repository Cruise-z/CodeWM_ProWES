"""Board representation and operations for Caro game.

The Board class manages a grid-based game state, providing methods
for checking boundaries, querying occupancy, and detecting game-end conditions.
"""

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Rectangular board implementation for Caro game.

    Stores game state as a 2D matrix where each cell can be None (empty),
    Player.X, or Player.O. Provides utility functions for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board with specified size.

        Args:
            size: Side length of the square board. Default is 15.
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size: int = size
        # Create empty board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within valid board dimensions.

        Args:
            row: row coordinate to check
            col: column coordinate to check

        Returns:
            True if both indices are within [0, size), False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player in cell defined at (row, col).

        Args:
            row: row coordinate
            col: column coordinate

        Raises:
            IndexError: if either argument is not in bounds.

        Returns:
            Cell's occupant (Player or None)
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if cell identified by (row, col) is not occupied.

        Args:
            row: row coordinate
            col: column coordinate

        Raises:
            IndexError: if either argument is not in bounds.

        Returns:
             True if cell is None, False otherwise
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a marker in cell defined at (row, col).

        Args:
             row: row coordinate
             col: column coordinate
             player: player identifier to place

        Raises:
             ValueError: if cell is not in bounds or already occupied
             Index Error: if coordinates are invalid
       """
        if not self.in_bounds(row, col):
           raise IndexError("Coordinates out of bounds.")
        
        if not self.is_empty(row, col):
           raise ValueError(
                f"Cannot place {player} at ({row}, {col}): cell is already occupied.")

        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Determine if all cells on board are non-empty.

        Iterates to check if every slot in grid has a Player,
          which indicates a DRAW condition.

        Returns:
             True if board is completely filled, False otherwise.
        """
        for rows in self.grid:
             for cell in rows:
                  if cell is None:
                       return False
                  
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) the internal grid.

        Useful for inspecting or serialising board without modifying internals.

        Returns:
             New 2-D list mimicking current board occupancy
         """
        return [row[:] for row in self.grid]