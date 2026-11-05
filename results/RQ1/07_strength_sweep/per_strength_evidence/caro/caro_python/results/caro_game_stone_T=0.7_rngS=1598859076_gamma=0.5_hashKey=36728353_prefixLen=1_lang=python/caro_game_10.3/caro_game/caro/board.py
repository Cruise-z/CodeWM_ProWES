"""Board representation and operations for Caro game.

Provides a 15x15 grid implementation with bounds checking,
cell occupation management, and full-board status inspection.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the Caro game board.

    A mutable grid that stores player positions and provides
    utilities for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board; must be >= 1.

        Raises:
            ValueError: If size is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within valid board limits.

        Args:
            row: zero-based vertical offset
            col: zero-based horizontal offset

        Returns:
            True if both indices are within [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: zero-based vertical offset
            col: zero-based horizontal offset

        Returns:
            player who owns the position, or None if unoccupied

        Raises:
            IndexError: If either argument is not in valid board limits.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a board cell is not owned.

        Args:
            row: zero-based vertical offset
            col: zero-based horizontal offset

        Returns:
             True if cell is None, False otherwise.
        """
        return self.get_cell(row, col) is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a marker at a specified board cell.

        Args:
             row: zero-based vertical offset
             col: zero-based horizontal offset
             player: player identifier to place

        Raises:
             ValueError: If cell is not in bounds or already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f"Cannot place {player} at ({row}, {col}): out of bounds"
            )
        if not self.is_empty(row, col):
           raise ValueError(
                f"Cannot place {player} at ({row}, {col}): cell already occupied by {self.get_cell(row, col)}"
            )
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Check if all cells on board are taken.

        Iterates to find first None cell.

        Returns:
             True if board is completely filled, False otherwise.
        """
        for row in range(self.size):
           for col in range(self.size):
                 if self.is_empty(row, col):
                     return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) the internal grid state.

        Useful for inspecting current board content without mutating the board itself.

        Returns:
             New 2-D list representing the current board grid.
        """
        return [row[:] for row in self.grid]