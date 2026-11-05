"""Board representation and operations for the Caro game."""

from typing import List, Optional, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Players can occupy cells with their pieces (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be positive.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: Final[int] = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The Player occupying the cell, or None if empty.

        Note:
            Caller must ensure that row and col are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            Caller must ensure that row and col are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player who occupies this cell.

        Note:
            Caller must ensure that row and col are in bounds and the cell is empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal grid representation.

        Returns:
            A new list of lists containing the same Player or None values as the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]