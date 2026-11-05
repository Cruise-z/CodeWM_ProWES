"""Board representation and operations for the Caro game."""

from typing import List, Final

from .types import Player


class Board:
    """A square game board for the Caro game.

    The board is represented as a 2D list of Player or None values,
    where None indicates an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with the given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        
        self.size: Final[int] = size
        self.grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player at the specified cell position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The player who owns the cell, or None if the cell is empty.
            
        Precondition: The coordinates must be in bounds.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.

        Precondition: The coordinates must be in bounds.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified cell position.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to place at the cell.

        Precondition: The coordinates must be in bounds and the cell must be empty.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            self.grid[row][col] is not None 
            for row in range(self.size) 
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Player | None]]:
        """Return a deep copy of the board's grid for external access.

        Returns:
            A new 2D list containing the same values as the internal grid.
        """
        return [row[:] for row in self.grid]