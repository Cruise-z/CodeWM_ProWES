"""Board representation and operations for the Caro game."""

from typing import List, Optional, final

from .types import Player


@final
class Board:
    """Represents the game board for Caro.

    The board is a square grid of a fixed size (default 15x15) where each cell
    can be occupied by a Player ('X' or 'O'), or empty (None).
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.

        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        # Initialize the grid with None values (empty cells)
        self._grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if the coordinates are valid (between 0 and size - 1 inclusive),
            False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the player occupying the specified cell.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            The Player occupying the cell if it's occupied, or None if the cell
            is empty. Assumes coordinates are valid (checked by caller).

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")

        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the specified cell is empty (contains None).

        Args:
            row: The row index of the cell.
            col: The column index of the cell.

        Returns:
            True if the cell is empty (contains None), False otherwise.
            Assumes coordinates are valid (checked by caller).

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")

        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the specified cell to be occupied by the given player.

        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The Player to place in the cell.

        Raises:
            IndexError: If the coordinates are out of bounds (violates contract).
            ValueError: If the cell is not empty (already occupied).
        """
        if not self.in_bounds(row, col):
            raise IndexError("Cell coordinates out of bounds")

        if not self.is_empty(row, col):
            raise ValueError("Cannot place player on an occupied cell")

        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are occupied.

        Returns:
            True if every cell on the board contains a Player, False otherwise.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self.is_empty(row, col):
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board as a 2D list.

        Returns:
            A new 2D list representing the board state. Modifying this
            returned list does not affect the original board.
        """
        # Create a deep copy of the grid to avoid external modifications
        return [row[:] for row in self._grid]