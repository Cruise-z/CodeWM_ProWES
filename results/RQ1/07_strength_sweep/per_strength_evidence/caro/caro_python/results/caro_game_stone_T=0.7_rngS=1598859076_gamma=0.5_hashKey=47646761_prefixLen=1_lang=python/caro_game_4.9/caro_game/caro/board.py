"""
Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, boundary checking, and
detection of full boards.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .types import Player


class Board:
    """
    Represents the game board for a Caro game.

    The board is a square grid of a given size (default 15x15) where
    each cell can either be empty (None) or contain a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize the board with a given size.

        Args:
            size: The size of the square board (defaults to 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List["Player | None"]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid boundaries, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Get the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.

        Raises:
            IndexError: If coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check if the cell at the specified position is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.

        Raises:
            IndexError: If coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds")
        
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
        Place a player's stone on the board at the specified position.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing the stone.

        Raises:
            IndexError: If coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place a stone on an occupied cell")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check if the board is completely full.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List["Player | None"]]:
        """
        Return a deep copy of the board as a 2D list.

        This provides a snapshot of the board's current state without
        exposing the internal mutable structure.

        Returns:
            A new 2D list containing copies of the board's state.
        """
        return [row[:] for row in self.grid]