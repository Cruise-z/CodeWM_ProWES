"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid.

    The board is initialized with a given size (default 15x15).
    Each cell can hold a Player enum value (X or O) or None indicating empty.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            The Player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.

        Args:
            row: Row index.
            col: Column index.
            player: Player to place at the position.

        Raises:
            IndexError: If the position is out of bounds.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the coordinates are within the board size, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells have players, False otherwise.
        """
        return all(
            self.grid[i][j] is not None
            for i in range(self.size)
            for j in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a matrix.

        Returns:
            A new 2D list containing the current board state.
        """
        return [row[:] for row in self.grid]