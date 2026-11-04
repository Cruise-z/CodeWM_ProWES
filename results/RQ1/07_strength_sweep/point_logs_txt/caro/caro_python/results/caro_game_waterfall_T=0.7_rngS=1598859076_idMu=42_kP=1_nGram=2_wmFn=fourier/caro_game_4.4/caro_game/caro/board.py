"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a given size (default 15x15) where each cell
    can contain a player's stone (Player.X or Player.O) or be empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the Board with a given size.

        Args:
            size: The number of rows/columns of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the position (row, col) is within the board, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell to query.
            col: The column index of the cell to query.

        Returns:
            The player occupying the cell if occupied, None otherwise.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is currently unoccupied.

        Args:
            row: The row index of the cell to check.
            col: The column index of the cell to check.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone in the specified cell.

        Args:
            row: The row index of the cell to fill.
            col: The column index of the cell to fill.
            player: The player whose stone is being placed.
        """
        if self.get_cell(row, col) is not None:
            raise ValueError("Cannot place stone on an occupied cell")
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board has no empty cells remaining.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self._grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the internal board representation.

        Returns:
            A new two-dimensional list representing the current state of the board.
        """
        return [row[:] for row in self._grid]