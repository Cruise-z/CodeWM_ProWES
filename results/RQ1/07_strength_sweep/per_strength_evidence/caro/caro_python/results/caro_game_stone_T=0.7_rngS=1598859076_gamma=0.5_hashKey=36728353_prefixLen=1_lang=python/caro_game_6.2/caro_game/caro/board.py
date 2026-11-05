"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods for cell access, bounds checking, and board state
detection. The Board is immutable in terms of size once initialized.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The Board maintains a grid of cells where each cell can be empty
    or contain a Player (X or O). The grid is square and its size is
    fixed at initialization time.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The width and height of the square board. Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given row and column coordinates are within board limits.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: The row coordinate of the desired cell.
            col: The column coordinate of the desired cell.

        Returns:
            The Player occupying the cell or None if the cell is empty.
            Assumes that (row, col) are valid board indices.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine whether a specified board cell is empty.

        Args:
            row: The row coordinate of the desired cell.
            col: The column coordinate of the desired cell.

        Returns:
            True if the specified cell is None, False otherwise.
            Assumes that (row, col) are valid board indices.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on an empty board cell.

        Args:
            row: The row coordinate of the targeted cell.
            col: The column coordinate of the targeted cell.
            player: The player placing their mark.

        Raises:
            ValueError: If the specified coordinates are invalid or the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f"Cell ({row}, {col}) is out of bounds for a {self.size}x{self.size} board"
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot place player {player.name} at ({row}, {col}): cell is already occupied"
            )
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell contains a Player, False if any cell is None.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid for inspection or external access.

        This ensures external consumers receive a copy and cannot inadvertently
        modify the internal state of the board.

        Returns:
            A new two-dimensional list representing the current board state.
        """
        return [row[:] for row in self.grid]