"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representaion of the Caro game board.

    The board is a square grid of given size, initially filled with None values
    representing empty cells.

    Attributes:
        size: The dimension of the square board.
        grid: A 2D list representing the board state.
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

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if row and col are within the board bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place on the board.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player on an occupied cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if no cell contains None, False otherwise.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]