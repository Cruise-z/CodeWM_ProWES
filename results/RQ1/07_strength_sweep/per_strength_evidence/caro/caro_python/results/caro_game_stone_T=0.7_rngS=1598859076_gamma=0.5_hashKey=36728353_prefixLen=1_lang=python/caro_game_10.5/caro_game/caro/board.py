"""Board representation and operations for Caro game.

The Board class manages a grid-based game state, providing methods
for checking boundaries, querying occupancy, and detecting game-end conditions.
"""

from typing import List, Optional, Tuple
from .types import Player


class Board:
    """Rectangular board implementation for Caro game.

    Internally stores a 2D list of players or None values.
    Supports standard board operations including boundary checks,
    occupancy queries, and full-board determination.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board; must be positive.

        Raises:
            ValueError: If size is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    
    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within valid board dimensions.

        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            True if both indices are within [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size


    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player currently at the specified board cell.

        Caller must have already validated row and col are in bounds.

        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            Player occupying the position, or None if unoccupied.
        """
        return self.grid[row][col]


    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a marker at the specified board cell.

        Caller must have already validated row and col are in bounds
        and cell is not occupied.

        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.
            player: Player placing marker.
        """
        self.grid[row][col] = player


    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified board cell is not occupied.

        Caller must have already validated row and col are in bounds.

        Args:
            row: Vertical coordinate.
            col: Horizontal coordinate.

        Returns:
            True if cell is None, False otherwise.
        """
        return self.grid[row][col] is None


    def is_full(self) -> bool:
        """Determine if all cells on board are occupied.

        Iterates to check each cell for None values.

        Returns:
            True if board is completely filled, False otherwise.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.is_empty(row, col):
                    return False
        return True


    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy of the board grid.

        Useful for inspecting current state without risk of mutation.

        Returns:
             Deep copy (shallow list, deep contents) as two dimensional list.
        """
        return [row[:] for row in self.grid]