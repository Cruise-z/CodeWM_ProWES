"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representaion of the Caro game board.

    The board is a square grid of given size, initiallly populated with None
    values indicating empty cells.

    Attributes:
        size: The dimension of the square board grid.
        grid: A 2D list representing the board state where each cell holds
              a Player value (X or O) or None indicating an empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board grid. Must be positive integer.
                   Defaults to 15.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if both row and col are within acceptable range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Assumption: This method is called only by trusted sources that
                    first ensure row and col are within bounds via 'in_bounds'.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            The Player occupying the cell (X or O) or None if unoccupied;
            caller confirms bounds via 'in_bounds' method.

        Raises:
            IndexError: If the given row or cols are outside the board bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for the board of size {self.size}"
            )
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check that the specified cell is currently unoccupied.

        Assumption: This method is called only by trusted sources that
                    first ensure row and col are within bounds via 'in_bounds'.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if the cell at (row, col) is None, i.e. unoccupied. False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places the given player's stone ont the specified cell.

        Assumption: This method is called only by trusted sources that
                    first ensure row and col are within bounds and cell is empty;

        Args:
            row: Zero-based row index.
            col: Zero-based column index.
            player: The player to place its stone.

        Raises:
            IndexError: If the given row or cols are outside the board bounds.
            ValueError: If the specified cell is NOT empty (already occupied).
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for the board of size {self.size}"
            )
        if not self.is_empty(row, col):
            raise ValueError(f"Position ({row}, {col}) is already occupied")

        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Detectsif all cells have been filled by players.

        Returns:
            True if every cell on the board contains a Player token,
            Falseotherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provides a deepcopy of the current board state for external use.

        Returns:
            A new 2D list containing current board state that is independent/
            a deepcopy from the internal representation.
        """
        return [row[:] for row in self.grid]