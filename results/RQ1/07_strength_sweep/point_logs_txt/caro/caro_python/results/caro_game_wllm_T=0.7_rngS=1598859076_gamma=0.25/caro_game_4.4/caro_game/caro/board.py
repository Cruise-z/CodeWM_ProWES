"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a 2D grid.

    The board is initialized with a fixed size and supports operations
    such as checking cell boundaries, occupancy, and determining if the board is full.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default is 15).
        
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [[None] * size for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position (row, col) is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.
            
        Returns:
            True if the position is within the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific position on the board.

        Requires that the position is within bounds.

        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            The player at the specified position, or None if unoccupied.
            
        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position is out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the given position is empty.

        Requires that the position is within bounds.

        Args:
            row: Row index.
            col: Column index.
            
        Returns:
            True if the cell is empty (None), False otherwise.
            
        Raises:
            IndexError: If the position is out of bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the given position on the board.

        Requires that the position is within bounds and the cell is currently empty.

        Args:
            row: Row index.
            col: Column index.
            player: Player to place at the specified position.
            
        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position is out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set cell occupied by another player")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list containing the current state of the board.
        """
        return [row[:] for row in self.grid]