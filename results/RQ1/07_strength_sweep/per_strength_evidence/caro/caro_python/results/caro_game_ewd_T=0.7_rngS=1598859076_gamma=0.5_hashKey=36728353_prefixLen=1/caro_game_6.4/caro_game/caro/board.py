"""Board representation and operations for the Caro game.

This module implements the Board class which manages the 15x15 grid
used in the Caro game. It provides methods to check bounds, determine
cell occupation, and manage the board state.
"""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the game board.

    A 15x15 grid (by default) that stores player positions.
    Supports bounded access and state queries.

    Attributes:
        size (int): The width and height of the square board (default is 15).
        grid (List[List[Optional[Player]]]): 2D list representing the board,
            where None indicates an empty cell and Player values indicate
            occupied positions.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new board of given size.

        Args:
            size (int): The width and height of the square board (default is 15).
                       Must be positive (>=1).

        Raises:
            ValueError: If size parameter is not positive (<=1).
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within board boundaries.

        Args:
            row (int): The horizontal position (0-based index) to check.
            col (int): The vertical position (0-based index) to check.

        Returns:
            bool: True if both indices are within valid ranges (0 to size-1),
                  False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row (int): The horizontal position (0-based index) to query.
            col (int): The vertical position (0-based index) to query.

        Raises:
            IndexError: If the specified coordinates are invalid.

        Returns:
            Optional[Player]: The player who owns the cell or None if the
                cell is empty. Caller guarantees valid bounds before this call.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is completely unoccupied.

        Args:
            row (int): The horizontal position (0-based index) to check.
            col (int): The vertical position (0-based index) to check.

        Raises:
            IndexError: If the specified coordinates are invalid.

        Returns:
            bool: True if the specified board cell contains NO player,
                  False otherwise. Caller guarantees valid bounds before this call.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified board cell to mark ownership.

        Args:
            row (int): The horizontal position (0-based index) to update.
            col (int): The vertical position (0-based index) to update.
            player (Player): The new owner for the specified board cell.

        Raises:
            IndexError: If the specified coordinates are invalid.

        Post-Condition:
            Cell at row, col is set to given player (non-nil).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if self.grid[row][col] is not None:
            # Technically should be checked at game logic layer
            # But let's be defensive here
            raise ValueError(
                f"Cannot set already occupied position ({row}, {col})",
            )
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on board are populated.

        This check iterates to find if any empty cell exists on board.

        Returns:
            bool: True if all cells are non-empty,
                  False if at least one empty cell exists.
        """
        return not any(
            cell is None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the board grid matrix for observation.

        This is typically used for visualization purposes by external clients.

        Returns:
            List[List[Optional[Player]]]: Deep copy of internal grid
                to enable read-only inspection without modifying the board instance.
        """
        return [
            [player for player in row] for row in self.grid
        ]