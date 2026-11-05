"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board representation for Caro game.

    A 15x15 grid by default, with bounds checking and cell state tracking.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the specified coordinates are within board dimensions.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Returns:
            The player who owns this cell, or None if unoccupied.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is not occupied.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Returns:
            True if the position is not taken, False otherwise.

        Raises:
             IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds.")
            
        return self.grid[row][col] is None
    
    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified board cell to mark it as occupied by the player.

        Args:
            row: Row index (0-based) to update.
            col: Column index (0-based) to update.
            player: Player whose mark should be set.

        Raises:
             ValueError: If the position is not in bounds or already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(
                f'Position ({row}, {col}) is not in bounds for a {self.size} x {self.size} board'
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f'Position ({row}, {col}) is already occupied.'
            )
        self.grid[row][col] = player
    
    def is_full(self) -> bool:
        """Determine whether board contains only filled cells.

        This indicates a potential game draw.

        Returns:
             True if all cells are populated, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the internal grid.

        This allows external access to current board states.

        Returns:
             Deep copy (list) representation.
        """
        return [row[:] for row in self.grid]