"""Board representation and operations for Caro game.

The Board class manages the 15x15 grid (by default) and provides methods
for checking boundaries, occupancies, and detecting when the board is full.
"""

from typing import List, Optional, cast, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player

BoardMatrix = List[List[Optional["Player"]]]
"""A type alias for a 2D list representing the board grid."""


class Board:
    """Represents the Caro game board.

    A mutable grid that stores player positions and provides helper
    functions for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size.

        Args:
            size: Width and height of the square board. Default is 15.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size = size
        # Initialize an empty board with None values
        self.grid: BoardMatrix = [[None for _ in range(size)] for _ in range(size)]

    def inBounds(self, row: int, col: int) -> bool:
        """Check whether a given position is within the board.

        Args:
            row: row coordinate
            col: column coordinate

        Returns:
            True if the position is valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def getCell(self, row: int, col: int) -> Optional["Player"]:
        """Retrieve the player who owns a given cell, if occupied.

        Args:
            row: row coordinate
            col: column coordinate

        Returns:
            The owning player if the position is occupied, None if unoccupied.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.inBounds(row, col):
            raise IndexError(f"Cell [{row}, {col}] is not in bounds.")
        return self.grid[row][col]

    def isEmpty(self, row: int, col: int) -> bool:
        """Check if a given cell is not occupied.

        Args:
            row: row coordinate
            col: column coordinate

        Returns:
            True if the position is not taken, False otherwise.

        Raises:
            IndexError: If the position is not in bounds.
        """
        return self.getCell(row, col) is None

    def setCell(self, row: int, col: int, player: "Player") -> None:
        """Place a marker at the specified coordinates.

        Args:
            row: row coordinate
            col: column coordinate
            player: Player to place on this cell.

        Raises:
            IndexError: If the position is not in bounds.
            ValueError: If the position is already occupied.
        """
        if not self.inBounds(row, col):
            raise IndexError(f"Cannot place marker at [{row}, {col}]: not in bounds.")
        
        if not self.isEmpty(row, col):
            raise ValueError(
                f"Cannot place marker at [{row}, {col}]: position already occupied by {self.getCell(row, col).__repr__()}"
            )
        self.grid[row][col] = player
    
    def isFull(self) -> bool:
        """Check if all cells on board are taken.

        Iterates to check if every slot is non-empty.

        Returns:
             True if the board is completely filled, False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def toMatrix(self) -> BoardMatrix:
        """Provide a deep copy view of the board grid.

        This allows external access to current board content without
        modifying internal state.

        Returns:
             New 2d list of players or None values, preserving original content.
        """
        return [row[:] for row in self.grid]