"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15).
    Each cell can be occupied by a Player (X or O) or remain empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The size of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row coordinate to check.
            col: Column coordinate to check.

        Returns:
            True if coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell.

        Requires the coordinates to be in bounds.
        This method does not perform bounds checking.

        Args:
            row: Row coordinate of the cell.
            col: Column coordinate of the cell.

        Returns:
            The Player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Requires the coordinates to be in bounds.
        This method does not perform bounds checking.

        Args:
            row: Row coordinate of the cell.
            col: Column coordinate of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to be occupied by a player.

        Requires the coordinates to be in bounds and the cell to be empty.
        This method does not perform validation checks.

        Args:
            row: Row coordinate of the cell.
            col: Column coordinate of the cell.
            player: The player to set the cell to.

        Raises:
            ValueError: If the cell is not empty.
        """
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a cell that is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board is full, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid for external viewing.

        Returns:
            A new nested list representing the board state.
        """
        return [row[:] for row in self.grid]