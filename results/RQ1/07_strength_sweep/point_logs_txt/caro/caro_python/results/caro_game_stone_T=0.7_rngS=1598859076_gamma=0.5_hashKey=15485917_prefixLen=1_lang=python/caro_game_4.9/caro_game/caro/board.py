"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, defaulting to 15x15.
    Each cell can contain a Player (X or O) or be empty (None).

    Attributes:
        size: The dimension of the square board.
        grid: A 2D list representing the current board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with the specified size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at the specified position on the board.

        Assumes that the coordinates are valid (within board boundaries).
        The caller is responsible for ensuring this.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the specified position on the board is empty.

        Assumes that the coordinates are valid (within board boundaries).
        The caller is responsible for ensuring this.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's stone at the specified position on the board.

        Assumes that the coordinates are valid and the cell is currently empty.
        The caller is responsible for these validations.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing the stone.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board is completely filled with stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Returns:
            A nested list representing the current board state.
        """
        return [row[:] for row in self.grid]