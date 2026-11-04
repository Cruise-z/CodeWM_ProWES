"""Board representation and operations for the Caro game."""

from typing import List, Final

from .types import Player


class Board:
    """A square game board for the Caro game.

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state,
              where each cell contains a Player or None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the specified size.

        Args:
            size: The dimension of the square board. Must be >= 1.
                  Defaults to 15 for standard Caro games.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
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

        Precondition: The coordinates must be within board boundaries.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Precondition: The coordinates must be within board boundaries.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell position.

        Precondition: The coordinates must be within board boundaries,
                      and the cell must be empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if no cells are empty (None), False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a deep copy of the board's state matrix.

        Returns:
            A new 2D list with the same content as the internal grid.
        """
        return [row[:] for row in self.grid]