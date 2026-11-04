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
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Requires the position to be within bounds.
        This method does not perform bounds checking.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            The player at the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.

        Requires the position to be within bounds and the cell to be empty.
        This method does not perform validation checks.

        Args:
            row: Row index.
            col: Column index.
            player: The player to set in the cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Requires the position to be within bounds.
        This method does not perform bounds checking.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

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
        """Get a deep copy of the board grid for external viewing.

        Returns:
            A new nested list representing the board grid.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]