"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, initialized with empty
    cells represented by None. Players occupy cells with their respective
    symbols (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given row and column coordinates are within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player at the specified position.

        Assumes the coordinates are valid (within board boundaries).
        The caller must ensure coordinates are in-bound before calling.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the specified position is currently unoccupied.

        Assumes the coordinates are valid (within board boundaries).
        The caller must ensure coordinates are in-bound before calling.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Occupies the specified position with the given player's symbol.

        Assumes the coordinates are valid (within board boundaries) and
        the cell is currently empty. These checks are the responsibility
        of the caller (e.g. GameEngine), not this method.

        Args:
            row: The row index of the cell to set.
            col: The column index of the cell to set.
            player: The player's symbol to place in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the grid have been occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Useful for observers or external inspection of the current board state.

        Returns:
            A nested list representing the current board layout.
        """
        return [row[:] for row in self.grid]