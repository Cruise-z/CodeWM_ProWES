"""Board representation and operations for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """Represents the game board as a square grid."""

    def __init__(self, size: int = 15) -> None:
        """Initialize the board with a given size.

        Args:
            size: The size of the square board (default is 15).
        
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")

        self.size: int = size
        # Initialize grid with None values
        self.grid: List[List[Optional['Player']]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the given position is within the board boundaries.

        Args:
            row: Row index to check
            col: Column index to check
            
        Returns:
            True if both row and col are within valid range, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional['Player']:
        """Get the player occupying the specified cell.

        Requires that the position is within bounds.
        This method doesn't verify bounds; caller must ensure validity.

        Args:
            row: Row index
            col: Column index

        Returns:
            Player who occupies this cell or None if empty
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether the specified cell is empty.

        Requires that the position is within bounds.
        This method doesn't verify bounds; caller must ensure validity.

        Args:
            row: Row index
            col: Column index

        Returns:
            True if the cell is None, indicating it's empty
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """Set the player in the specified cell.

        Requires that:
        - The position is within bounds.
        - The cell is currently empty.

        This method doesn't verify either condition; caller must ensure validity.

        Args:
            row: Row index
            col: Column index
            player: Player to place in this cell
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the board is completely filled.

        Returns:
            True if no cells contain None, indicating all cells are occupied
        """
        # Check all rows and columns
        for row in self.grid:
            if None in row:
                return False
        return True

    def to_matrix(self) -> List[List[Optional['Player']]]:
        """Provide a deep copy of the grid as a matrix.

        Returns:
            A new nested list with same structure containing the current state
        """
        # Perform a deep copy of the grid
        matrix = []
        for row in self.grid:
            new_row = row.copy()  # Creates shallow copy of list, but elements are immutable (None or Player instance)
            matrix.append(new_row)  
        return matrix