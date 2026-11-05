"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size (default 15x15),
    where each cell can be empty (None) or occupied by a player (X or O).

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with a given size.

        Args:
            size: The dimension of the square board (must be >= 1).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Gets the player at the specified position on the board.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player occupying the cell (Player.X or Player.O) if occupied,
            or None if empty.

        Note:
            This method does not validate bounds - callers must ensure
            (row, col) are valid indices.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the specified position on the board is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Note:
            This method does not validate bounds - callers must ensure
            (row, col) are valid indices.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Sets the specified position on the board to the given player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player (Player.X or Player.O) to set in the cell.

        Note:
            This method does not validate bounds or emptiness - callers
            must ensure (row, col) are valid indices and that the cell
            is currently empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board has no empty cells left.

        Returns:
            True if all cells are occupied (no None values), False otherwise.
        """
        return all(
            cell is not None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]