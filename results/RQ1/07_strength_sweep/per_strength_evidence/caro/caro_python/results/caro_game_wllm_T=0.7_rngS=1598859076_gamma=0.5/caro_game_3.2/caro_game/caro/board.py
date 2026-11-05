"""Board representation and operations for the Caro game."""

from typing import List, Optional, Self

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initialized with None values
    representing empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at the specified position.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the specified cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]