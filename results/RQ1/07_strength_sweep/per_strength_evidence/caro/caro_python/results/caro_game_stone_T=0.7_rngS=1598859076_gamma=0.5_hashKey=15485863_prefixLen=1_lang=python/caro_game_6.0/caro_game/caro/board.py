"""Board representation and operations for the Caro game."""

from typing import List, Final
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    Cells can be occupied by a Player (X or O) or None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: Final[int] = size
        # Create an empty board with None values
        self.grid: Final[List[List[Player | None]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: Row index to check
            col: Column index to check

        Returns:
            True if (row, col) is within the board, False otherwise
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the occupant of a cell at position (row, col).

        Requires: in_bounds(row, col) must be True.

        Args:
            row: Row index of the cell
            col: Column index of the cell

        Returns:
            The player occupying the cell, or None if it's empty
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at position (row, col) is empty.

        Requires: in_bounds(row, col) must be True.

        Args:
            row: Row index of the cell
            col: Column index of the cell

        Returns:
            True if the cell is empty (contains None), False otherwise
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player on the cell at position (row, col).

        Requires: in_bounds(row, col) must be True and is_empty(row, col) must be True.

        Args:
            row: Row index of the cell
            col: Column index of the cell
            player: Player to place in the cell
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells in the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the board as a 2D list.

        Returns:
            A new 2D list representing the state of the board
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]