"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of specified size, initially filled with None values
    indicating empty cells. Cells are accessed via (row, col) coordinates.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player occupying the specified cell.

        Requires that the cell is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player who occupies the cell or None if empty.

        Raises:
            ValueError: If the cell indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out of bounds")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if the specified cell is currently unoccupied.

        Requires that the cell is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is None, false otherwise.

        Raises:
            ValueError: If the cell indices are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out of bounds")
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's mark on the specified cell.

        Requires that the cell exists and is currently empty.

        Args:
            row: Row index where the player wants to place a mark.
            col: Column index where the player wants to place a mark.
            player: Player who places the mark (X or O).

        Raises:
            ValueError: If the cell indices are out of bounds or if the cell 
                        is already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Cell ({row}, {col}) is out of bounds")
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is occupied.

        Returns:
            True if no cells contain None, false otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Obtain a deep copy of the board's current state.

        Returns:
            A new 2-dimensional list reflecting current cell states,
            suitable for external observation without affecting internal game state.
        """
        # Perform a deep copy of rows and their contents
        return [row[:] for row in self.grid]