"""Board representation and operations for the Caro game."""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of given size initialized with None values.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be positive.
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a cell at the specified position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell (either X or O), or None if empty.

        Raises:
            IndexError: If the given coordinates are out of bound.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bound")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the specified cell is unoccupied, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the content of a cell at the specified position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to occupy the cell (either X or O).

        Raises:
            IndexError: If the given coordinates are out of bound.
            ValueError: If the specified cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bound")
        if not self.is_empty(row, col):
            raise ValueError("Can't overwrite an existing stone")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with stones.

        Returns:
            True if every cell on the board is occupied, False otherwise.
        """
        return all(
            cell is not None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board state as a 2D list.

        Returns:
            A new 2D list containing the current state of the board.
        """
        return [row[:] for row in self.grid]