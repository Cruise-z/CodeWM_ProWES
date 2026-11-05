"""Board representation and operations for Caro game."""

from typing import List, Optional, cast

from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking, occupancy queries,
    and full-board status checking.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

        Args:
            size: Side length of the square board. Must be >= 1.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        self.size: int = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board.

        Args:
            row: Row index (0-based).
            col: Column index (0-based).

        Returns:
            True if both indices are within valid bounds [0, size), False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the occupant player of the specified cell.

        Args:
            row: Row index (0-based) to query.
            col: Column index (0-based) to query.

        Raises:
            IndexError: If the position is not in bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell at ({row}, {col}) is not in bounds for a {self.size}x{self.size} board")
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is unoccupied.

        Args:
            row: Row index (0-based) to check.
            col: Column index (0-based) to check.

        Raises:
            IndexError: If the position is not in bounds.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Place a player marker in an unoccupied cell.

        Args:
            row: Row index (0-based) to update.
            col: Column index (0-based) to update.
            player: Player to place on board.

        Raises:
            IndexError: If the position is not in bounds.
            ValueError: If the position is already occupied.
        """
        if not self.in_bounds(row, col):
            raise IndexError(f"Cell at ({row}, {col}) is not in bounds for a {self.size}x{self.size} board")
        if not self.is_empty(row, col):
            raise ValueError(f"Cannot place player {player.value} at ({row}, {col}): cell is already occupied")
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if all cells on board are occupied.

        Returns:
            True if every position contains a Player, False otherwise.
        """
        return all(
            cell is not None
            for row in self.grid
            for cell in row
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create an independent copy (deep copy) of the board grid.

        This can be used to serialize or observe the board without risk of mutation.

        Returns:
            A new nested list representing the current board grid.
        """
        return cast(
            List[List[Optional[Player]]],
            [row[:] for row in self.grid]
        )