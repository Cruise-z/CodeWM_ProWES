"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially filled with None values
    representing empty cells. Players can place their stones (X or O) on empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the position is within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified cell position.

        Requires: (row, col) are in bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Requires: (row, col) are in bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone on the specified cell.

        Requires: (row, col) are in bounds and the cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if no empty cells remain, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid as a 2D list.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]