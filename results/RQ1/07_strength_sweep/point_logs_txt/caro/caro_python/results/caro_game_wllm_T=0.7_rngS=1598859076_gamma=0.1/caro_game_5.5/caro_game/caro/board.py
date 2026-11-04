"""Board representation and operations for the Caro game."""

from typing import List, NoReturn

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size initialized with empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be positive.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values representing empty cells
        self.grid: List[List[Player | None]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the content of a cell at the specified position.

        Requires that the given coordinates are valid (checked by in_bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player occupying the cell (X or O), or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified position is empty.

        Requires that the given coordinates are valid (checked by in_bounds).

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a cell to the specified player.

        Requires that the given coordinates are valid (checked by in_bounds)
        and that the cell is currently empty (checked by is_empty).

        Args:
            row: The row index.
            col: The column index.
            player: The player to set at the specified position.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if every cell contains a Player, False otherwise.
        """
        return all(cell is not None for row in self.grid for cell in row)

    def to_matrix(self) -> List[List[Player | None]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list containing the current state of the board.
        """
        return [row[:] for row in self.grid]