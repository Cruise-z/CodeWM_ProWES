"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default 15).
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the coordinates are valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell or None if empty.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to the given player.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: Player to occupy the cell.

        Raises:
            IndexError: If the specified coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a non-empty cell")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with pieces.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(self.get_cell(row, col) is not None 
                   for row in range(self.size) 
                   for col in range(self.size))

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board state as a 2D list.

        Returns:
            A new 2D list representing the current board state.
        """
        return [row[:] for row in self.grid]