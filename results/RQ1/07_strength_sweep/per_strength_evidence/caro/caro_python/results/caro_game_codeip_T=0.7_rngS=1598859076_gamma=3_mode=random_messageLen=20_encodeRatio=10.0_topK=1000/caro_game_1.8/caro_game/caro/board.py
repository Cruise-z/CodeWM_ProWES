"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """A square game board for the Caro game.

    The board is represented as a 2D list of Player or None values.
    Coordinates are zero-based.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be at least 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified cell.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            The player at the cell, or None if empty.

        Note:
            Caller is responsible for ensuring coordinates are in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Returns:
            True if the cell is empty, False otherwise.

        Note:
            Caller is responsible for ensuring coordinates are in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.
            player: The player to place at the cell.

        Note:
            Caller is responsible for ensuring coordinates are in bounds
            and that the cell is empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]