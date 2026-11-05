"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15).
    Each cell can be empty (None) or occupied by a player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board (default 15).
                  Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.

        Requires: in_bounds(row, col) must be True.
        This method does not perform bounds checking.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Requires: in_bounds(row, col) must be True.
        This method does not perform bounds checking.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by the given player.

        Requires: in_bounds(row, col) must be True, and is_empty(row, col) must be True.
        This method does not perform validation checks.

        Args:
            row: Row index.
            col: Column index.
            player: The player to set the cell to.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]