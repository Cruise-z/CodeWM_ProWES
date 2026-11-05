"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a square grid of a specified size, initialized with empty
    cells represented by None. Players occupy cells with their respective
    symbols (Player.X or Player.O).
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes the board with the given size.

        Args:
            size: The dimension of the square board. Must be at least 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size = size
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given row and column coordinates are within board boundaries.

        Args:
            row: The row index to check.
            col: The column index to check.

        Returns:
            True if coordinates are valid (within 0 <= row < size and 0 <= col < size),
            False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the player at a specific location on the board.

        Assumes the coordinates are valid (in bounds); callers are responsible
        for validating coordinates before calling.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            The player at that position, or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specific location on the board is currently unoccupied.

        Assumes the coordinates are valid (in bounds); callers are responsible
        for validating coordinates before calling.

        Args:
            row: The row index.
            col: The column index.

        Returns:
            True if the cell is None, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's symbol at a specific location on the board.

        Assumes the coordinates are valid and the cell is currently empty;
        callers are responsible for enforcing these conditions before calling.

        Args:
            row: The row index.
            col: The column index.
            player: The player placing their mark.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the board are filled.

        Returns:
            True if no cells are None, False otherwise.
        """
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the internal board representation.

        Useful for observers or external inspection of the current board state.

        Returns:
            A nested list representing the current board state.
        """
        # Perform a deep copy
        return [row[:] for row in self.grid]