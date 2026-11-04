"""Board representation and operations for the Caro game."""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of a specified size, initially filled with None values
    representing empty cells.

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A 2D list representing the board state, where each element is either
              a Player enum value or None for empty cells.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row coordinate to check.
            col: The column coordinate to check.

        Returns:
            True if both row and col are within valid range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a cell at the given coordinates.

        Precondition: The coordinates must be within bounds.
                      Call `in_bounds` before calling this method if uncertain.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            The Player who occupies the cell, or None if the cell is empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Precondition: The coordinates must be within bounds.
                      Call `in_bounds` before calling this method if uncertain.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to be occupied by the specified player.

        Precondition: The cell must be empty and coordinates must be within bounds.
                      Both `in_bounds` and `is_empty` should be checked before calling.

        Args:
            row: The row coordinate of the cell.
            col: The column coordinate of the cell.
            player: The player who will occupy the cell.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Coordinates out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot set a non-empty cell")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players' stones.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy of the board's grid as a 2D list.

        This allows external observers to view the board state without
        affecting the internal representation.

        Returns:
            A new 2D list containing copies of the board state.
        """
        return [row[:] for row in self.grid]