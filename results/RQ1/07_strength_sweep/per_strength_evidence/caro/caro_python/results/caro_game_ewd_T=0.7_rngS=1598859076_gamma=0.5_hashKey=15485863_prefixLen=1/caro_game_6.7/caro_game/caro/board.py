"""Board representation and operations for the Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of size x size, initially empty.
    Cells can be occupied by a Player (X or O) or None.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The width and height of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        
        self.size: int = size
        # Create an empty grid filled with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size 
            for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the occupant of a cell at the given coordinates.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player occupying the cell, or None if it's empty.

        Precondition:
            The coordinates must be within the bounds of the board (checked via in_bounds).
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player on the cell at the given coordinates.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player placing the piece.

        Precondition:
            The coordinates must be within the bounds and the cell must be empty (checked via in_bounds and is_empty).
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a cell is within the boundaries of the board.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the coordinates are valid for this board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is currently unoccupied (contains None).

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if the cell is unoccupied (contains None), false otherwise.
            
        Precondition:
            The coordinates must be within the bounds of the board (checked via in_bounds).
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells in the board are occupied.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.get_cell(row, col) is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create and return a deep copy of the internal grid representation.

        Returns:
            A new list of lists representing the board state.
        """
        # Create new list to prevent mutation of the original internal state
        return [row[:] for row in self.grid]