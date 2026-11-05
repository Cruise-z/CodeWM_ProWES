"""
Board representation andoperations for the CaroGame.

This module provides the Board class which encapsulates a square grid
of players and offers helper methods for checking cell validity,
occupation status, and boundary conditions.
"""

from typing import List, Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class Board:
    """
    A square game board forCaroGame.
    
    Represents a grid of fixed-size where each cell caneitherbe empty(None)
    or hold a player (Player.X or Player.O). Itprovides methods for
    checking cell validity, getting and settingcell contents, and determining
    ifthegridis full.
    """
    
    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square boardof thegiven size.
        
        Args:
             size: The dimensionsofthe square board. Must be >= 1.
             
        Raises:
             ValueError: if size isless than 1.
        """
        if size < 1:
             raiseValueError("Board size must be >= 1")
        
        self.size =size
        self.grid: List[List['Player | None']] = [
            [None] * self.size for _ in range(self.size)
        ]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
         Check ifthegiven coordinatesarewithintheboundaries.
       
        Args:
            )row: The zero-based row index.
             col: The zero-based column index.
             
        Return:
             Trueif both rowandcolarewithin validrange[0,size), Falseotherwise.
        """
         return 0 <= row < self.size and 0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> 'Player | None':
       """Gettheplayer occupyingthespecifcell.
       
        Requires: in_bounds(row, col) is True.
        This methodassumesvalidcoordinatesarepassed.
       
        Args:
            )row: The zero-based row index.
             col: The zero-based column index.
             
        Return:
            The Player(X orO) ifthecellis occupied, or Noneifitisempty.
        """
         return self.grid[row][col]
    
    def is_empty(self, row: int, col: int) -> bool:
        """
         Check ifthegivencellisempty.
       
        Requires: in_bounds(row, col) is True.
        This methodassumesvalidcoordinatesarepassed.
       
        Args:
            )row: The zero-based row index.
             col: The zero-based column index.
             
        Return:
             Trueifthegivencellis None, Falseotherwise.
        """
         return self.grid[row][col] is None
    
    
     def set_cell(self, row: int,  col: int, player: 'Player ') -> None:
        """
         Settheplayeratthegivencell.
       
        Requires: in_bounds(row,  col) is True and is_empty(row, col) is True.
        This methodassumesvalidcoordinatesandemptycellassignmentarepassed.
       
        Args:
            )row: The zero-based row index.
             col: The zero-based column index.
             .player: The Player(X orO)to placeat the cell.
        """
         self.grid[row ][col] =player
    
    def is_full(self) -> bool:
        """
         Check ifthegamenoardisfullyoccupied.
       
        Return:
             Trueifnoemptycellularremains, Falseotherwise.
        """
         for row in range (self .size):
           for col in range (self .size):
           if self.grid[ro w][ col] is None:
              return False
          return True
    
    def to_matrix(self) -> List[List ['Player | None]]:
        """
         Createadepcopyofthegirdforexternalinspection.
       
        Return:
             A new  two-di mensional listrepresentingthe currentstate of the board.
        """
         return [ row[:] for row in  self.grid]