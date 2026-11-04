"""Board representation and operations for the Caro game."""

from typing import List, Optional, Self

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initialized with empty cells.
    Each cell can contain either a Player's stone (X or O) or be empty (None).

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if a position is within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position is within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at a specific position on the board.

        Assumes the position is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at the given position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific cell is empty.

        Assumes the position is within bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's stone at a specific position.

        Assumes the position is within bounds and empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board is completely filled with stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            all(cell is not None for cell in row) for row in self.grid
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the board's grid.

        Returns:
            A new 2D list representing the current board state.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]