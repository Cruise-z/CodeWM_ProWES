"""Board representation and operations for the Caro game."""

from typing import List, Optional

from caro.types import Player


class Board:
    """Represents the game board for Caro.

    The board is a square grid of given size initialized with None values,
    indicating empty cells. Cells can be set to Player.X or Player.O.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The dimension of the square board (default 15).

        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
        self.size = size
        # Initialize grid with None values
        self.grid: List[List[Optional[Player]]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given coordinates are within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the position is inside the board, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Get the content of a cell at the given coordinates.

        Precondition: The position must be within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            Player if the cell is occupied, None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check if the cell at the given coordinates is empty.

        Precondition: The position must be within bounds.

        Args:
            row: Row index.
            col: Column index.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the cell at the given coordinates to the specified player.

        Precondition: The position must be within bounds and empty.

        Args:
            row: Row index.
            col: Column index.
            player: Player to set the cell to.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Check if all cells on the board are filled.

        Returns:
            True if the board is completely filled, False otherwise.
        """
        return all(all(cell is not None for cell in row) for row in self.grid)

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the board's grid.

        Returns:
            A new 2D list representing the board state.
        """
        return [row[:] for row in self.grid]