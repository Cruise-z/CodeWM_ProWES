"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented as None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board instance.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific position on the board.

        Assumes the given position is within bounds.
        The caller is responsible for ensuring bounds are checked.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that position (Player.X or Player.O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Assumes the given position is within bounds.
        The caller is responsible for ensuring bounds are checked.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a specific cell to a player.

        Assumes the given position is within bounds and empty.
        The caller is responsible for ensuring these preconditions are met.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to set the cell to (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if all cells are occupied (no None values), False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the internal board representation.

        Returns:
            A new nested list representing the current board state.
        """
        return [row[:] for row in self.grid]