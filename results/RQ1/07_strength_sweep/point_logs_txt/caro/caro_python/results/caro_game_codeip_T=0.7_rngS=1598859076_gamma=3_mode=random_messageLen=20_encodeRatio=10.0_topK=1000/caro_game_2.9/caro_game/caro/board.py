"""Board representation and operations for the Caro game."""

from typing import List, Final

from .types import Player


class Board:
    """A square game board for the Caro game.

    The board is represented as a 2D list of Player or None values,
    where None indicates an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player at the specified cell position.

        Precondition: The coordinates must be in bounds.
        Callers are responsible for ensuring coordinates are valid.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Precondition: The coordinates must be in bounds.
        Callers are responsible for ensuring coordinates are valid.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell position.

        Precondition: The coordinates must be in bounds and the cell must be empty.
        Callers are responsible for ensuring these conditions are met.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to set at the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if the board is full, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the board's grid as a 2D list.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return [row[:] for row in self.grid]