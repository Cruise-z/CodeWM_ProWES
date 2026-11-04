"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, where each cell can either
    be empty (None) or occupied by a player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default: 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: Final[int] = size
        self.grid: List[List[Player | None]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell if occupied, None otherwise.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player to place on the cell.

        Raises:
            ValueError: If the cell is out of bounds or not empty.
        """
        if not self.in_bounds(row, col):
            raise ValueError("Position is out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Position is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the internal board representation.

        Returns:
            A new list of lists representing the current state of the board.
        """
        return [row[:] for row in self.grid]