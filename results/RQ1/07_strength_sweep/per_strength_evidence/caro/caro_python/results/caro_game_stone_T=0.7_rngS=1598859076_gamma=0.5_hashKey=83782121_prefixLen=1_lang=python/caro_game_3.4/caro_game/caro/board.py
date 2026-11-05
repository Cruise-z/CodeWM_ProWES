"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, defaulting to 15x15.
    Each cell can be empty (None) or occupied by a player (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize the grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.

        Requires that the coordinates are within bounds.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The player occupying the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Requires that the coordinates are within bounds.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by the given player.

        Requires that the coordinates are within bounds and the cell is empty.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player to set the cell to.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cell is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid as a matrix.

        Returns:
            A new list of lists representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]