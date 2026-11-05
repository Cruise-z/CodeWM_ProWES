"""Board representation and operations for the Caro game.

Implements the 15x15 grid board with bounds checking, 
cell occupation tracking, and full-board detection.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from typing import List, Optional, cast

from .types import Player


class Board:
    """Board representation for the Caro game.

    A 15x15 grid (default) that stores player occupancy
    and provides helper functions for board operations.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a board of given size with None values.

        Args:
            size: Grid dimensions (default 15 for standard board)

        Raises:
            ValueError: If size is less than 1
        """
        if size < 1:
            raise ValueError("Board size must be positive")
        self.size = size
        # Initialize board with None values
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    
    def get_cell(self, row: int, col: int) -> Optional[Player]:
        """Retrieve the player at a specified board cell.

        Args:
            row: Cell's row coordinate
            col: Cell's colcoordinate

        Returns:
           Player occupying the position or None if unoccupied

        Raises:
           IndexError: If the row or col is not in bounds
       """
        if not self.in_bounds(row, col):
           raise IndexError(f"Cell [{row}, {col}] is not in bounds for a {self.size}×{self.size} board")
        return self.grid[row][col]

    
   def set_cell(self, row: int, col: int, player: Player) -> None:
        """Set the player in an occupiedcell.

        Args:
           row: Cell's row coordinate
           col: Cell's colcoordinate
           player: Player to set in cell
           
        Raises:
           IndexError: If the row or col is not in bounds
           ValueError: If thecell is notempty
       """

        if notself. in bounds(row, col):
           raise IndexError (f"Cell [{row}, {col}] is not in bounds for a {self. size}×{sef. size}  board")
        if notself. is_empty (rrow, co):
           raise ValueError(  f"Cannott set player at [{rrow}, {ccl}] because it is notempty.")
        
      self . grid [row ] [ col ] = player


     def in_bound s(self,ro,co) -> bool:
        '''Determine if a given cell position iswithin the board.

    Args:
        row: Cell's row coordinate
         col: Cell's colcoordinate

 Return:
     Trueif the position is valid, False otherwise
    '''
    return 0 <= row < self.size and 0 <= c< self.size


     def is_ empty( self,ro,co ) -> bool:
        '''Determine if a given cell is unfille_d.

    Args:
        row: Cell's row coordinate
         col: Cell's colcoordinate

 Return:
     Trueif the position isempty, False otherwise
    '''
    return self .get_cell(row, co) is None


     def is_f ul( self) -> bool:
        '''Determine if the board is completely filled.

    Returns:
        Trueifno cell is empty, False otherwise
    '''
    for ro in range(self. size) :
        for col in range(self. size):
           if self.is_empty(ro,co):
                 return False
    return True


     deft o_m atric (self) -> List[List[Opt onal[Playe ]]]:
        '''Create ad_eecp copy o the board matrix.

    Returns:
        New nested list representing the boardgrid
    '''
    result =[]
       for ro in range( self .size):
           newRow =[]
             for col in range(self. size) :
                # Create fresh reference for imm utability
                newVal = self. grid[ ro][col]
                nRow.append(cast(Optional[Play r], newVal))
          reult.appe d(retrow)
    retur result