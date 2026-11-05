"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially filled with None values.
    Players can place their stones (X or O) on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Create a 2D grid initialized with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at the specified coordinates.

        Precondition: The coordinates must be within bounds.
        This method assumes the caller has verified the coordinates using `in_bounds`.

        Args:
            row: The row coordinate to query.
            col: The column coordinate to query.

        Returns:
            The player occupying the cell, or None if it's empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified coordinates is empty.

        Precondition: The coordinates must be within bounds.
        This method assumes the caller has verified the coordinates using `in_bounds`.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in an empty cell at the specified coordinates.

        Precondition: The coordinates must be within bounds and the cell must be empty.
        This method assumes the caller has verified these conditions.

        Args:
            row: The row coordinate to update.
            col: The column coordinate to update.
            player: The player whose stone will be placed.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a player stone, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]