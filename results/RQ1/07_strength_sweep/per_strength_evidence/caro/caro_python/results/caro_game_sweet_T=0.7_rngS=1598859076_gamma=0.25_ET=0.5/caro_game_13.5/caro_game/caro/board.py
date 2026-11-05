"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representaion of the Caro game board.

    The board is a square grid of given size, initiallly populated with None values,
    indicating empty cells. Players can make moves by setting cells to their marker.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The edge length of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if row and col are within range [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying a cell at the specifiedcoordinates.

        Assumption: This method is only called on cells known to be in bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player occupying the cell, or None if unoccupied.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at the specified coordinates is empty.

        Assumption: This method is only called on cells known to be in bounds.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specifiedcoordinates.

        Assumption: This method is only called on cells known to be in bounds and empty.

        Args:
            row: The row index of the cell .
            col: The column index of the cell.
            player: The player whose marker will inhabit the cell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Detect if all cells on the board are occupied.

        Returns:
            True if all cells have a player marker, False otherwise.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board'sinternal grid to prevent mutation from outside.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]