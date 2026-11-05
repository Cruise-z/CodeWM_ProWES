"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size (default 15x15).
    Each cell can be empty (None) or occupied by a player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size (int): The size of the square board. Must be >= 1.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        # Initialize with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            bool: True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the cell at the given coordinates.

        Assumes that the coordinates are within bounds.
        This method does not validate the coordinates.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            Player | None: The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Assumes that the coordinates are within bounds.
        This method does not validate the coordinates.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.

        Returns:
            bool: True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by the given player.

        Assumes that the coordinates are within bounds and the cell is empty.
        This method does not validate these preconditions.

        Args:
            row (int): The row coordinate.
            col (int): The column coordinate.
            player (Player): The player to set in the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            bool: True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid for external viewing.

        Returns:
            list[list[Player | None]]: A new 2D list representing the board.
        """
        # Create a deep copy of the grid
        return [row[:] for row in self.grid]