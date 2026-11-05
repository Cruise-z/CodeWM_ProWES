"""
Board representation and operations for the Caro game.

This module provides the Board class which encapsulates the game board,
including methods for checking cell validity, setting and getting cell values,
and checking if the board is full.

Classes:
    Board: Represents the game board and provides methods for board manipulation.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player


class Board:
    """
    Represents the game board for a Caro game.
    
    The board is implemented as a 2D list (matrix) where each element represents 
    a cell on the board. Cells can be empty (None) or occupied by a Player (X or O).
    
    Attributes:
        size (int): The dimension of the square board (defaults to 15).
        grid (List[List[Player | None]]): A 2D list representing the board.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a new Board with the specified size.
        
        Args:
            size (int): The size of the square board. Must be >= 1.
                        Defaults to 15.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        # Initialize empty grid with None values
        self.grid: List[List['Player | None']] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check whether the specified coordinates are within the board bounds.
        
        Args:
            row (int): Row index to check.
            col (int): Column index to check.
            
        Returns:
            bool: True if both row and col are valid (0 <= row < size and 0 <= col < size).
        """
        return 0 <= row < self.size and 0 <= col < self.size

    def get_cell(self, row: int, col: int) -> 'Player | None':
        """
        Get the player occupying a specific cell on the board.
        
        This method requires the cell coordinates to be valid (in bounds)
        and caller is responsible for checking bounds beforehand.
        If coordinates are outside the board bounds this behavior is undefined.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            Player | None: The player occupying that cell, or None if unoccupied.
        """
        return self.grid[row][col]

    def is_empty(self, row: int, col: int) -> bool:
        """
        Check whether the specified cell on the board is empty (None).
        
        This method requires the cell coordinates to be valid (in bounds)
        and caller is responsible for checking bounds beforehand.  
        If coordinates are outside the board bounds this behavior is undefined.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            
        Returns:
            bool: True if the cell is occupied by none, False otherwise.
        """
        return self.grid[row][col] is None

    def set_cell(self, row: int, col: int, player: 'Player') -> None:
        """
        Set the player at the specified position on the board.
        
        This method requires cell coordinates to be valid (in bounds) AND empty
        and caller is responsible for checking both conditions beforehand.  
        If coordinates are outside the board bounds or already occupied
        this behavior is undefined.
        
        Args:
            row (int): Row index of the cell.
            col (int): Column index of the cell.
            player (Player): The player to place at the specified position.
        """
        self.grid[row][col] = player

    def is_full(self) -> bool:
        """
        Check whether all the squares of the board have been occupied.
        
        This method iterates over each square on the board to check for emptiness.
        For larger boards, this could impact performance but is necessary for
        determining draw conditions.
        
        Returns:
            bool: True iff every space is occupied with a player.
        """
        for row in range(self.size):
            for col in range(self.size):
                if self.grid[row][col] is None:
                    return False
        return True

    def to_matrix(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the board as a 2D list.
        
        This creates and returns an independent deep-copy of the board's internal grid.
        Changes made to this returned matrix do not affect the underlying board.
        This method is intended to provide external access to board content
        for UI, analytics and serialization purposes.
        
        Return:
           List[List[Player | None]] : A new 2d list containing current game board.
        """
        # Create and return a shallow deep-copy of the grid 
        return [row[:] for row in self.grid]