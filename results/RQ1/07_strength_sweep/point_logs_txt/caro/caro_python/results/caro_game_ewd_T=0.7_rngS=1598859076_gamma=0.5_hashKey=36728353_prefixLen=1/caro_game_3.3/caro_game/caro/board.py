"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a given position.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            The player at the position, or None if the cell is empty.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at a given position.

        Args:
            row: Row index.
            col: Column index.
            player: The player to set at the position.

        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell that is not empty")
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board is completely filled with players' stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new list of lists representing the current state of the board.
        """
        return [row[:] for row in self.grid]