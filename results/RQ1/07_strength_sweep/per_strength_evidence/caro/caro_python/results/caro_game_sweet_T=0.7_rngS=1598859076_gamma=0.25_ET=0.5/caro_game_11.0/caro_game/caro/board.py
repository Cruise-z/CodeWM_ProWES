"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representa a square grid-based game board for the Caro game.

    The board is initialized with a fixed size (default 15x15) and each cell
    can hold a Player enum value (X or O) or None indicating an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board grid; must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self.size = size
        # Initialize empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a coordinate pair is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if row and col are within range [0, size), false otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a board cell.

        Assumption: This method is only called on cells known to be in bounds.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            The Player occupying the cell (X or O) or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Indicate whether a board cell is unoccupied.

        Assumption: This method is only called on cells known to be in bounds.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if the cell at (row, col) is None, otherwise False.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on an empty board cell.

        Assumption: This method is only called on cells known to be in bounds and empty.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.
            player: The Player enum constant placing their mark.

        Raises:
            ValueError: If the cell at (row, col) is NOT empty.
        """
        if not self.is_empty(row, col):
            raise ValueError("Cannot place a tile on an occupied cell.")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on the board are occupied.

        Returns:
            True if all cells have a Player value, otherwise False.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the internal board state for external use.

        Returns:
            A new 2D list of Players or Nones with the same shape.
        """
        return [row[:] for row in self.grid]