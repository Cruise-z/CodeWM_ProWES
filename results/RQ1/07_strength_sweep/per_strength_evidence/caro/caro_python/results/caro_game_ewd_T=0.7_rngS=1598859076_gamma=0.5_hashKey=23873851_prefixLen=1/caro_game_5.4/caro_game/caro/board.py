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

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell.

        Requires that the cell is within bounds.
        This method doesn't check bounds; calling code must ensure validity.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player who occupies the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player.

        Requires that the cell is within bounds and empty.
        This method doesn't check bounds or emptiness; calling code must ensure validity.

        Args:
            row: Row index.
            col: Column index.
            player: Player to place on the cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check whether a cell (row, col) is within the board boundaries.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is within bounds; False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a cell (row, col) is empty.

        Requires that the cell is within bounds.
        This method doesn't check bounds; calling code must ensure validity.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty; False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check whether the board is completely filled.

        Returns:
            True if no cell is None; False otherwise.
        """
        # Check all cells in grid
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list mirroring the current state of board.
        """
        # Perform a deep copy of the grid
        return [row[:] for row in self.grid]