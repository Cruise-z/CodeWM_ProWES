"""Board representation and operations for the Caro game."""
from typing import List, Final
from .types import Player


class Board:
    """A 15x15 grid representing the Caro game board.
    
    The board supports operations for checking validity of moves,
    updating game state, and determining if the game is full.
    
    Attributes:
        size: The dimension of the square board (default 15).
        grid: Internal representation of the board as a 2D list.
    """
    
    def __init__(self, size: int = 15) -> None:
        """Initialize the board with given size.
        
        Args:
            size: The dimension of the square board. Must be >= 1.
            
        Raises:
            ValueError: If size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be at least 1")
            
        self._size: Final[int] = size
        # Initialize grid with None values representing empty cells
        self._grid: List[List[Player | None]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Check whether a position (row, col) is within board boundaries.
        
        Args:
            row: The row index to check.
            col: The column index to check.
            
        Returns:
            True if the position is valid, False otherwise.
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def get_cell(self, row: int, col: int) -> Player | None:
        """Get the player at a specific position.
        
        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            
        Returns:
            The player who owns this cell or None if empty.
            
        Note:
            Caller is responsible for ensuring the cell is within bounds.
        """
        return self._grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Check whether a cell is empty.
        
        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            
        Returns:
            True if the cell is None, False otherwise.
            
        Note:
            Caller is responsible for ensuring the cell is within bounds.
        """
        return self._grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player at a specific position.
        
        Args:
            row: The row index of the cell.
            col: The column index of the cell.
            player: The player to assign to the cell.
            
        Note:
            Caller is responsible for ensuring the cell is within bounds and empty.
        """
        self._grid[row][col] = player

    def is_full(self) -> bool:
        """Check whether every cell in the grid has a player.
        
        Returns:
            True if all cells are filled, False otherwise.
        """
        for row in self._grid:
            for cell in row:
                if cell is None:
                    return False
        return True

    def to_matrix(self) -> List[List[Player | None]]:
        """Create a copy of the grid for external access.
        
        Returns:
            Deep copy of internal grid.
        """
        return [row[:] for row in self._grid]