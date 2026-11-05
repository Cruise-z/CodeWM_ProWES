"""Board representation and operations for the Caro game.

This module implements the Board class which manages the 15x15 grid
used in Caro games. The Board provides methods for cell manipulation,
boundary checking, and state queries like full-board detection.
"""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the playing area for a Caro game.

    A 15x15 grid (by default) that stores the current state of the game.
    Each cell can hold a Player (X or O) or None (empty).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize grid with None values (empty cells)
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within the board.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently in the specified cell.

        Args:
            row: The row of the cell to retrieve.
            col: The column of the cell to retrieve.

        Returns:
            The Player occupying the cell or None if the cell is empty.
            Assumes that (row, col) are valid indices (in-bound).

        Raises:
            IndexError: If the provided indices are invalid.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a specified cell is empty.

        Args:
            row: The row of the cell to check.
            col: The column of the cell to check.

        Returns:
            True if the specified cell is None, False otherwise.
            Assumes that (row, col) are valid indices (in-bound).

        Raises:
            IndexError: If the provided indices are invalid.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on an empty cell.

        Args:
            row: The row of the cell to update.
            col: The column of the cell to update.
            player: The player (X or O) to place on this cell.

        Raises:
            IndexError: If the provided indices are invalid.
            ValueError: If the specified cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place player {player.value} at ({row}, {col}): cell is not empty")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy of the board grid.

        This is typically used for inspecting or serializing the board state
        without risk of mutating the internal state.

        Returns:
            A new 2-D list representing the board grid.
        """
        return [row[:] for row in self.grid]