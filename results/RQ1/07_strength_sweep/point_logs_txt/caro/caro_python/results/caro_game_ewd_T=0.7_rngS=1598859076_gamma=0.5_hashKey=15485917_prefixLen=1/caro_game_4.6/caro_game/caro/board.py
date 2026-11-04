"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default is 15x15),
    initialized with empty cells represented by None.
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

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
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
        """Retrieves the player at the specified position.

        Assumes the coordinates are valid (within bounds).
        Clients must ensure coordinates are valid before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at the specified position (Player.X or Player.O)
            or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a cell at the specified position is empty.

        Assumes the coordinates are valid (within bounds).
        Clients must ensure coordinates are valid before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's stone at the specified position.

        Assumes the coordinates are valid and the cell is empty.
        Clients must ensure these preconditions before calling this method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing their stone (Player.X or Player.O).
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board has no empty cells left.

        Returns:
            True if all cells are filled, False otherwise.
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