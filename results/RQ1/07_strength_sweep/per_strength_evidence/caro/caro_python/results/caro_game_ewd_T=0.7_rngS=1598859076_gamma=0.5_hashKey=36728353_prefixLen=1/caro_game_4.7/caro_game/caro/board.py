"""Board representation and operations for the Caro game.

This module implements the Board class which manages the game grid,
providing methods to check bounds, query cell occupancy, and manage
the game state.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of a specified size, initialized with
    None values to indicate empty cells. Cells are addressed using
    zero-based row and column indices.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a new Board with the specified size.

        Args:
            size: The width and height of the square board (default is 15).
                  Must be a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size = size
        # Initialize grid with None values to represent empty cells
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid bounds [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player who occupies a given cell.

        Args:
            row: The row coordinate of the cell to query.
            col: The column coordinate of the cell to query.

        Returns:
            The Player occupying the cell or None if the cell is empty.

        Raises:
            IndexError: If the row or col is outside the board dimensions.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a given cell is empty.

        Args:
            row: The row coordinate of the cell to check.
            col: The column coordinate of the cell to check.

        Returns:
            True if the cell contains None (i.e., is empty), False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player's piece on a given cell.

        Args:
            row: The row coordinate of the cell to fill.
            col: The column coordinate of the cell to fill.
            player: The player who is placing their piece.

        Raises:
            IndexError: If the row or col is outside the board dimensions.
            ValueError: If the cell is not empty before setting.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates are out of bounds.")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place piece on an occupied cell.")
        
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine whether all cells on the board are occupied.

        Returns:
            True if every cell contains a Player (i.e., the board is full),
            False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid representation.

        This allows external access to the board state without directly
        modifying the internal grid structure.

        Returns:
            A new list of lists representing the current state of the board,
            where None represents an empty cell and Player values represent
            occupied cells.
        """
        return [row[:] for row in self.grid]