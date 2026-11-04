"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, defaulting to 15x15.
    Each cell can be occupied by a Player (X or O) or remain empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row coordinate to check.
            col: Column coordinate to check.

        Returns:
            True if coordinates are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.

        Requires coordinates to be in bounds. Callers are responsible for
        ensuring the coordinates are valid.

        Args:
            row: Row coordinate.
            col: Column coordinate.

        Returns:
            The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Requires coordinates to be in bounds. Callers are responsible for
        ensuring the coordinates are valid.

        Args:
            row: Row coordinate.
            col: Column coordinate.

        Returns:
            True if cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by a player.

        Requires coordinates to be in bounds and the cell to be empty.
        Callers are responsible for ensuring these preconditions.

        Args:
            row: Row coordinate.
            col: Column coordinate.
            player: The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a nested list.

        This provides a snapshot of the board state for external viewing
        without exposing internal mutable structure.

        Returns:
            A new nested list representing the board state.
        """
        return [row[:] for row in self.grid]