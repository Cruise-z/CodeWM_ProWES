"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size (default 15x15) where
    each cell can contain a Player's stone ('X' or 'O') or be empty (None).

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with empty cells.

        Args:
            size: The dimension of the square board (must be >= 1).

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
        """Gets the player at the specified position on the board.

        Assumes the coordinates are valid (within bounds). Callers are
        responsible for ensuring coordinates are valid before calling this
        method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player at that cell (Player.X or Player.O), or None if empty.

        Raises:
            IndexError: If the coordinates are outside the board boundaries.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a cell at the given position is empty.

        Assumes the coordinates are valid (within bounds). Callers are
        responsible for ensuring coordinates are valid before calling this
        method.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the coordinates are outside the board boundaries.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a stone of the specified player at the given position.

        Assumes the coordinates are valid and the cell is currently empty.
        The caller is expected to validate these preconditions before calling.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player placing the stone (Player.X or Player.O).

        Raises:
            IndexError: If the coordinates are outside the board boundaries.
            ValueError: If the cell at the specified position is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone on occupied cell")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the board are filled.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        This provides a read-only view of the current board state.

        Returns:
            A new 2D list representing the current board layout.
        """
        return [row[:] for row in self.grid]