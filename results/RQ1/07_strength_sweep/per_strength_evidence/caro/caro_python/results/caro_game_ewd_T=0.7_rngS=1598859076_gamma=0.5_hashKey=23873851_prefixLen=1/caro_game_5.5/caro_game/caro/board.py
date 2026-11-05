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
        """Get the player occupying a cell at given coordinates.

        Assumes the cell is within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player who occupies the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to a player.

        Assumes the cell is within bounds and empty.

        Args:
            row: Row index.
            col: Column index.
            player: Player to place on the cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if coordinates are within the bounds of the board.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at given coordinates is empty.

        Assumes the cell is within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check whether all cells in the grid are occupied.

        Returns:
            True if no cells are empty, False otherwise.
        """
        # Check if any None cells exist in grid
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the grid as a list of lists.

        Returns:
            A new 2D list reflecting current state of board.
        """
        # Create deep copy of nested list
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            matrix.append(row.copy())
        return matrix