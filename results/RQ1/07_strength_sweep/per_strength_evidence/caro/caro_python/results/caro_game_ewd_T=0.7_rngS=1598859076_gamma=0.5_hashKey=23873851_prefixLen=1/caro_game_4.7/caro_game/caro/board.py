"""Board representation and operations for the Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Represents the game board as a square grid."""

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

        Requires that the position is within bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player occupying the cell or None if empty.
        """
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player in a cell.

        Requires that the position is within bounds and the cell is empty.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place in the cell.
        """
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a position is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell is empty.

        Requires that the position is within bounds.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if the board is completely filled.

        Returns:
            True if no cells are empty, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Return a deep copy of the board's grid as a matrix.

        Returns:
            A new 2D list representing the current state of the board.
        """
        # Create a deep copy of the grid
        matrix: List[List[Optional[Player]]] = []
        for row in self.grid:
            new_row: List[Optional[Player]] = []
            for cell in row:
                new_row.append(cell)
            matrix.append(new_row)
        return matrix