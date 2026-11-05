"""
Board representation and operations for the Caro game.

This module provides the Board class, which manages the game state
as a grid of cells, each containing either a Player (X or O) or None.
"""

from typing import List, Optional, Tuple

from .types import Player


class Board:
    """Represents the game board for Caro.
    
    The board is a square grid of configurable size (default 15x15).
    Each cell can contain a Player (X or O) or None, representing an empty space.
    
    Attributes:
        size (int): The number of rows/columns in the board.
        grid (List[List[Optional[Player]]]): A 2D list representing the board.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a new Board instance with the given size.
        
        Args:
            size (int): The size of the board (number of rows/columns). 
                Must be >= 1. Defaults to 15.
                
        Raises:
            ValueError: If the size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
            
        self.size: int = size
        # Initialize an empty grid with None values
        self.grid: List[List[Optional[Player]]] = [
            [None] * self.size for _ in range(self.size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """Checks if the given coordinates are within the board boundaries.
        
        Args:
            row (int): The row coordinate to check.
            col (int): The column coordinate to check.
            
        Returns:
            bool: True if the coordinates are within bounds, False otherwise.
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Returns the occupant of the cell at the given coordinates.
        
        Requires in_bounds(row, col) to be True, caller ensures this.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            
        Returns:
            Player | None: The occupant of the cell or None if empty.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """Checks if the cell at the given coordinates is empty.
        
        Requires in_bounds(row, col) to be True, caller ensures this.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            
        Returns:
            bool: True if the cell is empty, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: Player) -> None:
        """Places a player's marker on the cell at the given coordinates.
        
        Requires in_bounds(row, col) to be True, and is_empty(row, col) to be True.
        Caller guarantees these preconditions.
        
        Args:
            row (int): The row coordinate of the cell.
            col (int): The column coordinate of the cell.
            player (Player): The player to set the cell with.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """Checks if the board has no empty cells remaining.
        
        Returns:
            bool: True if the board is full, False otherwise.
        """
        return all(
            self.grid[i][j] is not None 
            for i in range(self.size) 
            for j in range(self.size)
        )

    def to_matrix(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the board grid.
        
        This allows external code to observe the board state without
        modifying the original internal representation.
        
        Returns:
            List[List[Optional[Player]]]: A fresh 2D list of cell contents.
        """
        return [row.copy() for row in self.grid]