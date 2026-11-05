"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initialized with empty cells.
    Each cell can contain either a Player (X or O) or None, indicating it's empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position on the board.

        Assumes the coordinates are valid (within bounds).
        The caller is responsible for ensuring validity.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at the given position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the specified position is currently empty.

        Assumes the coordinates are valid (within bounds).
        The caller is responsible for ensuring validity.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the specified position to the given player.

        Assumes the coordinates are valid (within bounds) and the cell is currently empty.
        The caller is responsible for enforcing these conditions.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the internal board representation.

        This provides a read-only view of the current board state.

        Returns:
            A list of lists representing the current board state.
        """
        return [row[:] for row in self.grid]