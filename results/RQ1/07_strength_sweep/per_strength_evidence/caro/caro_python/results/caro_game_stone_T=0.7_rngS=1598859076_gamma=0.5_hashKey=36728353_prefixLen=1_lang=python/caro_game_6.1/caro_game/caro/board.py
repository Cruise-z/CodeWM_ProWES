"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board representation for Caro game.

    A 15x15 grid by default, with bounds checking and cell state management.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

        Args:
            size: Grid size; must be positive integer.

        Raises:
            ValueError: If size is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the position (row, col) is within the board.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if both indices are within valid bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who owns a cell, or None if unoccupied.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player occupying the cell or None if the cell is empty.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position is not in bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell contains None, False otherwise.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position is not in bounds.")
        
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in an empty cell.

        Args:
            row: Row index.
            col: Column index.
            player: Player to place on board.

        Raises:
            IndexError: If the position is not in bounds.
            ValueError: If the position is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position is not in bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player in an occupied cell.")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on board are occupied.

        Returns:
            True if all cells are non-empty, False otherwise.
        """
        return all(
            cell is not None for row in self.grid for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        This returns a matrix representation for inspection or external usage,
        preserving original object integrity.

        Returns:
            A new nested list representing the board grid.
        """
        return cast(
            List[List[Optional[Player]]],
            [row[:] for row in self.grid]
        )