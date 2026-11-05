"""Board representation and operations for the Caro game."""

from typing import List, Optional, Union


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
        self.grid: List[List[Optional[str]]] = [[None for _ in range(size)] for _ in range(size)]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check if the position is within the board boundaries.

        Args:
            row: Row index to check.
            col: Column index to check.

        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[str]:
        """Get the content of a cell at a given position.

        Requires that the position is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            Player identifier (X or O) if the cell is occupied, None if empty.

        Raises:
            ValueError: If the position is out-of-bounds.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Position ({row}, {col}) is out-of-bounds for board of size {self.size}")
        
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Determine if a cell at a given position is empty.

        Requires that the position is within bounds.

        Args:
            row: Row index of the cell.
            col: Column index of the cell.

        Returns:
            True if the cell is empty, False otherwise.
        """
        return self.get_cell(row, col) is None

    def set_cell(self, row: int, col: int, player: str) -> None:
        """Set a player in a cell at a given position.

        Requires that the position is within bounds and the cell is currently empty.

        Args:
            row: Row index where to place the player.
            col: Column index where to place the player.
            player: Identifier of player ('X' or 'O') to place.

        Raises:
            ValueError: If the position is out-of-bounds or the cell is already occupied.
        """
        if not self.in_bounds(row, col):
            raise ValueError(f"Position ({row}, {col}) is out-of-bounds for board of size {self.size}")
        
        if not self.is_empty(row, col):
            raise ValueError(f"Cell ({row}, {col}) is already occupied")
            
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Determine if the entire board is full.

        Returns:
            True if no cells are empty, False otherwise.
        """
        # Check all cells in grid
        for row in self.grid:
            if None in row:
                return False
                
        return True
        
    def to_matrix(self) -> List[List[Optional[str]]]:
        """Provide a deep copy of the grid as a matrix for external observation.

        Returns:
            A new 2D List containing the current state of all cells in board.
        """
        # Creates and returns deep copy of board grid
        return [row[:] for row in self.grid]