"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size with cells that can be either
    None (empty) or populated by a Player (X or O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1.")
        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at a specific location on the board.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at the specified position or None if empty.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for a {self.size}x{self.size} board."
            )
        return self.grid[row][col]

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set a player at a specific location on the board.

        Args:
            row: The row index.
            col: The column index.
            player: The player to place at the specified position.

        Raises:
            IndexError: If the coordinates are out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for a {self.size}x{self.size} board."
            )
        if not self.is_empty(row, col):
            raise ValueError(
                f"Cannot place player {player.value} at ({row}, {col}). Cell is already occupied."
            )
        self.grid[row][col] = player

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a coordinate is within the board boundaries.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the coordinates are valid (within bounds), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def is_empty(self, row: int, col: int) -> bool:
        """Check if a cell at a specific location is empty.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is empty (contains None), False otherwise.

        Raises:
            IndexError: If the coordinates are out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(
                f"Coordinates ({row}, {col}) are out of bounds for a {self.size}x{self.size} board."
            )
        return self.grid[row][col] is None

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if all cells contain a player, False otherwise.
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]