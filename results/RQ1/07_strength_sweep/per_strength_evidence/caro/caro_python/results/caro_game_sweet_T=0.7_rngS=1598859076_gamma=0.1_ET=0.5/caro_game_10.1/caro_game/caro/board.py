"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board as a square grid.

    The board is initialized with a fixed size (default 15x15) and each cell
    can hold a Player enum value (X or O) or None indicating an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (height and width), must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the coordinate is valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a specific cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            The player occupying the cell (Player.X, Player.O) or None if empty.
            Will assertion-raise if coordinate is out of bounds - callers assert in-bounds beforehand.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a specific cell is empty.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty (content is None), False otherwise.
            Will assertion-raise if coordinate is out of bounds - callers assert in-bounds beforehand.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player in a specific cell.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.
            player: The player to place in the cell (Player.X or Player.O).

        Raises:
            AssertionError: If the coordinate is out of bounds or non-empty.
        """
        assert self.in_bounds(row, col), f"Position ({row}, {col}) is out of bounds"
        assert self.is_empty(row, col), f"Position ({row}, {col}) is already occupied"
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if every cell on the board is occupied.

        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self.grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid to prevent external mutation.

        Returns:
            A new 2D list containing copy of what was on the board.
        """
        return [row[:] for row in self.grid]