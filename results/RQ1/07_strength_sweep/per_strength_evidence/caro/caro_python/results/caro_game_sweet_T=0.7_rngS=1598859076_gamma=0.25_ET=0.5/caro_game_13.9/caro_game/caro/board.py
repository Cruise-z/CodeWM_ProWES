"""Board representation and operations for the Caro game."""

from typing import List, Optional

from .types import Player


class Board:
    """Representaion of the Caro game board.

    The board is a square grid of given size, initialilzed with None values
    representing empty cells.

    Attributes:
        size: The dimension of the square board (size x size).
        grid: A two-dimensional list representing the board state where eachcell
              contain either a Player enum constant (X or O) or None indicatingan
              empty cell.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board in cells. Must be positive integer.
                   Defaults to 15.

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * size for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if a board position is within legitimate indices.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if row and col are within range [0, size), false otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a board cell.

        Assumed pre-condition: `in_bounds(row, col)` must be true for valid access.
        Behavior is undefined if accessed off board.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            The Player who occupiesthe cell (X or O), or None ifempty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check that a board cell is currently unoccupied.

        Assumed pre-condition: `in_bounds(row, col)` must be true for valid
        access. Behavior is undefined if accessed off board.

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Returns:
            True if get_cell(row, col) returns None, otherwise False.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """ Set an occupied cell on the board .

        Assumed pre-conditions are `in_bounds(row, col)` and `is_empty(row, col).
        Behavior is undefined if attempted outside bounds or overriding a non-empty space.

        Args:
            row: Zero-based row indexwhere play occurs.
            col: Zero-based column indexwhere play occurs.
            player: The Player who will claimthecell.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Report whether board is completely fill ed wioth no vacancies .

        Returns:
            True if allcells on grid hold a Player enum constant.
             ReturnsFalse ootherwise i.e. ifeven onecell contain None
        """
        return all(
            self.grid[row][col] is not None
            for row in range(self.size)
            for col in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Provide a safe, immutable representation of current grid .

        Produces a new two-dimensional list identical to underlying internal state of self.grid .
        Ensures client modifications of return does not disturb actual internal board state ..

        Returns:
            A new two-dimensional list of same shapeas self.grid containing same values.
        """
        return [row[:] for row in self.grid]