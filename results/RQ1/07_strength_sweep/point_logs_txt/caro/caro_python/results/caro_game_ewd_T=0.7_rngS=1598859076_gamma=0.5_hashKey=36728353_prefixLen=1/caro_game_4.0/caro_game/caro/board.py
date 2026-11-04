"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board with a grid of players or None values.

    The board is initialized as an empty grid of size x size.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a square board of given size.

        Args:
            size: The dimension of the square board (default is 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self._size: final[int] = size
        self._grid: final[List[List[Optional[Player]]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player at the specified position.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            The player at the position, or None if empty.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty.

        Args:
            row: The row coordinate.
            col: The column coordinate.

        Returns:
            True if the cell is empty, False otherwise.

        Raises:
            IndexError: If the position is out of bounds.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at the specified position.

        Args:
            row: The row coordinate.
            col: The column coordinate.
            player: The player to place on the board.

        Raises:
            IndexError: If the position is out of bounds.
            ValueError: If the cell is not empty.
        """
        if not self.in_bounds(row, col):
            raise IndexError("Position out of bounds")
        if not self.is_empty(row, col):
            raise ValueError("Cannot place player on an occupied cell")
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if the board is completely filled with players.

        Returns:
            True if all cells are occupied, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self._grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Create a deep copy of the board grid.

        Returns:
            A new list of lists representing the board state.
        """
        return [row[:] for row in self._grid]