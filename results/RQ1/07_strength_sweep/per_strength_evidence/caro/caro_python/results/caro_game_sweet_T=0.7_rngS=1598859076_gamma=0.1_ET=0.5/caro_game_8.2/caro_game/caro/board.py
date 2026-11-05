"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size initialized with None values,
    indicating empty cells. Players can place stones on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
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
        """Get the player occupying a specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if it's empty.

        Raises:
            IndexError: If the given coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the given coordinates are out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player to occupy a specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player making the move.

        Raises:
            IndexError: If the given coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place a stone on an occupied cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell is occupied, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board state as a 2D list.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]