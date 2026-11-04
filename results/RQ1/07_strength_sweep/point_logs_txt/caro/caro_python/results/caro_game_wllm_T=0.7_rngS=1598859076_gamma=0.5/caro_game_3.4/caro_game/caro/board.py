"""Board representation and operations for the Caro game."""

from typing import List, Optional, Self

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size with cells initialized to None.
    Players can occupy cells, and the board tracks occupancy and fullness.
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
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board bounds.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who occupies the cell, or None if it's empty.

        Note:
            Caller must ensure coordinates are within bounds before calling.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            Caller must ensure coordinates are within bounds before calling.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place at the cell.

        Note:
            Caller must ensure coordinates are within bounds and cell is empty before calling.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board grid.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]