"""Board representation and operations for the Caro game.

This module provides the Board class which manages the state of the game
board, including its size, contents, and related operations like bounds
checking, cell state inspection, and board status determination.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the game board for the Caro game.

    The board is a rectangular grid (default 15x15) where each cell can contain
    a stone from one of the two players or remain empty. It supports checking
    boundaries, retrieving and setting cell states, and detecting if a board
    is full.

    Example usage:
        board = Board(size=15)  # Default 15x15 grid
        board.set_cell(7, 8, Player.X)
        occupant = board.get_cell(7, 8)  # Returns Player.X
        is_valid = board.in_bounds(7, 8)  # True
        is_full = board.is_full()  # False
        matrix = board.to_matrix()  # Deep copy of the internal board
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance with a specified size.

        Args:
            size (int): The dimension of the square board (size x size). Must be >= 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks whether the given position is within the board's dimensions.

        Args:
            row (int): The board row index to check.
            col (int): The board column index to check.

        Returns:
            bool: True if row and col are valid indices for the grid, otherwise False.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieves the current player at a specified position on the board.

        Assumes that the given position is within bounds.
        The caller is expected to ensure the validity of row and col parameters.

        Args:
            row (int): The board row index to retrieve from.
            col (int): The board column index to retrieve from.

        Returns:
            Optional[Player]: The occupying player at this cell (Player.X or Player.O)
                              or None if empty.

        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if a specified position on the board is currently empty.

        Assumes that the given position is within bounds.
        The caller is expected to ensure the validity of row and col parameters.

        Args:
            row (int): The board row index to inspect.
            col (int): The board column index to inspect.

        Returns:
            bool: True if cell at provided coordinates contains no stone (is None), else False.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Assigns a stone of the specified player at a position on the board.

        Assumes that the given position is within bounds and currently empty.
        The caller is expected to enforce preconditions like bounds checks and emptiness.

        Args:
            row (int): The board row index to update.
            col (int): The board column index to update.
            player (Player): The player (Player.X or Player.O) to place on the cell.

        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if all cells in the grid are filled.

        Iterates over all board cells to count whether any None values remain,
        signifying empty spaces.

        Returns:
            bool: True if all cells are filled with stones, otherwise false.
        """
        for row in range(self._size):
            for col in range(self._size):
                if self._grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns an immutable deep copy of the internal board representation.

        Useful for reading board states without direct mutable access to the internals.

        Returns:
            List[List[Optional[Player]]]: A nested list containing current player
                                         or None for empty spaces. Note that changes to
                                         the outer or nested lists do not affect the internal state.
        """
        return [row[:] for row in self._grid]