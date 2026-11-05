"""Board representation and operations for Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking, occupancy queries,
    and full-board detection.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

        Args:
            size: Width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        # Initialize board with None values representing empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a given position is within the board dimensions.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who owns a given cell, or None if unoccupied.

        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            The player who owns the cell, or None if the cell is empty.

        Raises:
            IndexError: If the specified coordinates are invalid.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds.")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the specified coordinate is valid and empty, False otherwise.

        Raises:
            IndexError: If the specified coordinates are invalid.
        """
        if not self.in_bound(row, col):
            raise IndexError("Coordinates out of bounds.")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's stone at the specified coordinates.

        Args:
            row: Row index (0-based) to place the stone.
            col: Column index (0-based) to place the stone.
            player: Player whose stone to place.

        Raises:
            IndexError: If the specified coordinates are invalid.
            ValueError: If the specified coordinates are not empty.
        """
        if not self.in_bound(row, col):
            raise IndexError("Coordinates out of bounds.")
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot place player {player} at ({row}, {col}), "
                + f"cell is already occupied by {self.grid[row][col]}."
            )
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether all cells on board are occupied.

        Returns:
             True if the board is full, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the board grid.

        This allows external access to current board content without
        risking accidental modification through returned object references.

        Returns:
             Deep copy (list.copy() for lists, and individual elements preserved)
             representing current board content.
        """
        return [row[:] for row in self.grid]