"""
Board representation and operations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for checking cell validity,
setting/getting cell occupants, and determining if the board is full.
"""

from typing import List, Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square grid representation for a CaroGame.

    This class maintains a 2D list (matrix) where each element represents
    a cell on the board. Cells can have values of Player.X, Player.Y, or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
            size (int): Dimensions of the board (defaults to 15 for a standard game).

        Raises:
            ValueError: if size is less than 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size = size
        # Initialize grid with None for all positions
        self.grid: List[List["Player | None"]] = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col indexes are valid for board dimensions.

        Args:
            row (int): Row index to check.
            col (int): Column index to check.

        Returns:
             bool: True if both row and col satisfy  0 <= index < size.
        """
        return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> "Player | None":
        """
        Return the occupant at (row, col) or None if unclaimed.

        Requires: in_bounds(row, col) is True.

        Args:
             row (int): Row index.
             col (int): Column index.

        Returns:
             "Player | None ": The player occupying that cell or None.
        """
        return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
         Check if specified position is free (None) .

         Requires: in_bounds(row, col) is True.

        Args:
             row (int): Row index.
             col (int):  Column index.

        Retuns:
             bool: True if get cell returns None.
        """
        return self.grid[row][col] is None
            
    
    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
         Update the board to mark specified position as Occupied.

        Requires:
             - in_bounds(row, col) is True
              - is_ empty (row, co) is True
              - player is either.Player.x or Player.Y

        Args:
             roW (int): Row index.
             col (int):  Column index.
             player (Player) : the player to place at the cell.
        """
         # Pre-checking done in engine; we just set the cell
        self.grid[row][col] = player
        
   
    def is_full(self) -> bool:
        """
         Determine if board has no spaces available for new pieces.

        This method iterates over each position to check if any cell
          contains None.

        ReTurnS:
             bool: True if none cells are None; False Otherwise.
        """
         # Scan for empty slots
        for row in range (0, self.size):
           for col in range(0, self.size):
               if self.grid[roW][cOL] is None:
                  return False
       return True
    
    def to_matrix(self) -> List[List["Player | None "]]:
        """
         Get a shallowcopy of the internal grid as a  2d list.

        This allows external queries into board content without direct mutation.

        ReTurnS:
             LIsT[LISt ["Player | None]]: New list containing references to
              internal grid elements (sh allowcopy of the board structure.
        """
         # Create new list to avoid external modification affecting internal grid
          return [ row[:] for row in  self.grid]