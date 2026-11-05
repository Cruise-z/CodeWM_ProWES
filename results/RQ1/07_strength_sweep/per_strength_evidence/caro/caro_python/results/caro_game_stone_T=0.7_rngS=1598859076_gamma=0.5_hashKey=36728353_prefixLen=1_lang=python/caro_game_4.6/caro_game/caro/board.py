"""Board representation and operations for the Caro game."""

from typing import List, Optional, overload

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with empty cells.
    Players occupy cells with their stones (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new square board of given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if the position (row, col) is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        This method requires that the position is valid (in_bounds).
        If the position is invalid, behavior is undefined.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        This method requires that the position is valid (in_bounds).
        If the position is invalid, behavior is undefined.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        This method requires that the position is valid (in_bounds) and empty.
        If the position is invalid or already occupied, behavior is undefined.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.
            player: The player who is placing their stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This allows external consumers to observe the board without
        modifying the internal state.

        Returns:
            A new 2D list representing the board grid.
        """
        return [row[:] for row in self.grid]