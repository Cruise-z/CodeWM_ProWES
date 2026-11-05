"""Board representation and operations for the Caro game."""

from typing import List, Optional, overload

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with empty cells.
    Players occupy cells with their stones (X or O). The board provides
    utilities for checking boundaries, cell occupancy, and detecting full boards.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of the specified size.

        Args:
            size: The width and height of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize grid with None values, representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column indices are within the board boundaries.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if both indices are within valid bounds (0 <= row < size and 0 <= col < size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a given cell.

        This method does not perform bounds checking; callers must ensure
        that (row, col) are within valid bounds.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            The player (Player.X or Player.O) occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        This method does not perform bounds checking; callers must ensure
        that (row, col) are within valid bounds.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in the specified cell.

        This method does not perform bounds or occupation checking;
        callers must ensure (row, col) are valid and the cell is empty.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.
            player: Player to set in the specified cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cell contains None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the internal grid representation.

        This allows external components to observe the board without
        modifying the actual internal state.

        Returns:
            A new list of lists containing the current state of the board.
        """
        return [row[:] for row in self.grid]