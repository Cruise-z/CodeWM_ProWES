"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size, initialized with None values
    representing empty cells. Players can occupy cells with their pieces.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at the given coordinates.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell, or None if empty.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for board of size {self.size}"
            )
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a cell at the given coordinates.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place on the cell.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for board of size {self.size}"
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot set cell ({row}, {col}) to {player}. Cell is already occupied by {self.grid[row][col]}"
            )
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are within the board,
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the given coordinates is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None),
            False otherwise.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for board of size {self.size}"
            )
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a matrix.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return [row[:] for row in self.grid]