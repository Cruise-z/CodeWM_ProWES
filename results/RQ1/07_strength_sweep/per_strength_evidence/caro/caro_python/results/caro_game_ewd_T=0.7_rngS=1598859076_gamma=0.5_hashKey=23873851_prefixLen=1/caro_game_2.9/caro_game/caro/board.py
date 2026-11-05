"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid structure
and all operations related to cell access, bounds checking, and occupancy.
"""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initially filled with None values
    indicating empty cells. Players can place their stones (X or O) on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Caro board.

        Args:
            size: The dimension of the square board (default is 15).
                  Must be positive.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Create a 2D grid initialized with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            Player who occupies the cell or None if empty.

        Requires:
            Cell coordinates must be in-bounds (checked by in_bounds method).
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)
            player: Player to place on the cell

        Requires:
            Cell coordinates must be in-bounds and empty (checked by engine before calling).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within the board boundaries.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            True if both indices are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Returns:
            True if the cell contains None, False otherwise.

        Requires:
            Cell coordinates must be in-bounds.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells contain a player stone, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Return a deep copy to prevent external modification of internal state
        return [row[:] for row in self.grid]