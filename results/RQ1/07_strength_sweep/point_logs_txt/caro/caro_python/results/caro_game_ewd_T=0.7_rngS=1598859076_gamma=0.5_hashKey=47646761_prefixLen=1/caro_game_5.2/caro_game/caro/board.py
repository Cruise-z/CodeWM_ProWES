"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board logic,
including storage, bounds checking, cell state management, and game status checking.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.

    The board is a square grid of configurable size (default is 15x15).
    Each cell can either be empty (None) or contain a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.

        Args:
            size: The size of the square board. Must be >= 1.
                  Defaults to 15 for standard Caro games.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List["Player | None"]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The zero-based row index to check.
            col: The zero-based column index to check.

        Returns:
            True if both row and col are within valid boundaries (0 <= row < size and 0 <= col < size),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player occupying a specific cell on the board.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.

        Returns:
            The Player (X or O) if the cell is occupied, None if it's empty.
            Note: Caller ensures coordinates are valid (in_bounds check).

        Raises:
            IndexError: If coordinates are outside the board.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell ({row}, {col}) is out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether a specific cell on the board is empty.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.

        Returns:
            True if the cell is empty (None), False if it's occupied.

        Note:
            Caller ensures coordinates are valid (in_bounds check).
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Set a player to occupy a specific cell on the board.

        Args:
            row: The zero-based row index of the cell.
            col: The zero-based column index of the cell.
            player: The Player (X or O) to place on the cell.

        Note:
            Caller ensures coordinates are valid (in_bounds check)
            and the cell is empty (is_empty check).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check whether all cells on the board have been occupied.

        Returns:
            True if all cells contain a player (no None values), False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the board's internal grid representation.

        This provides external code read-only access to the board's current state.

        Returns:
            A new two-dimensional list mirroring the internal grid structure.
        """
        return [row[:] for row in self.grid]