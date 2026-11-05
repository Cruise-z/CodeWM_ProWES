"""Board representation and operations for the Caro game.

This module provides the Board class which handles the 15x15 grid
representation, including cell access, bounds checking, and occupancy
detection.
"""

from typing import List, Optional, cast
from .types import Player


class Board:
    """Represents the game board for a Caro game.

    The board is a square grid of size x size, initially filled with None
    values representing empty cells. Players can place stones on empty cells
    to form lines and win the game.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The number of rows and columns in the square board.
                  Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell.

        Args:
            row: Row index of the cell to query.
            col: Column index of the cell to query.

        Returns:
            The player occupying the cell, or None if empty.

        Raises:
            IndexError: If row or col are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player's stone.

        Args:
            row: Row index of the cell to set.
            col: Column index of the cell to set.
            player: The player whose stone to place.

        Raises:
            IndexError: If row or col are out of bounds.
            ValueError: If the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
        
        if not self.is_empty(row, col):
            raise ValueError("Cannot place stone on already occupied cell")
            
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within valid range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is unoccupied.

        Args:
            row: Row index of the cell to check.
            col: Column index of the cell to check.

        Returns:
            True if the cell is None, False otherwise.

        Raises:
            IndexError: If row or col are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates are out of bounds")
            
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board is completely filled.

        Returns:
            True if no cells contain None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a matrix.

        Returns:
            A new nested list structure with the same contents as the grid.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            new_row: List[Optional[Player]] = []
            for cell in row:
                new_row.append(cell)
            matrix.append(new_row)
        return matrix