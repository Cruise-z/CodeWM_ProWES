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
    a cell on the board. Cells can have values of Player.X, Player.O, or None.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board.

        Args:
            size: The dimension (n x n)of the board. Must be >= 1.

        Raises:
           ValueError: if size < 1.
        """
        if size < 1:
            raise ValueError("Board size must be >= 1")
        
        self.size: int = size
        # Initialize grid with None for all positions
        self.grid: List[List["Player | None"]] = [[None for _ in range(size)] for _ in range(size)]
    
    def in_bounds(self, row: int, col: int) -> bool:
        """
        Check if row and col indexes are valid for board dimensions.

        Args:
             row: Row index to check.
             col:Columnindex tocheck.

        Return:
             True if both row and colarewithin [ 0 , s i z e ) .
         """  
        return 0 <= row < self.size and  0 <= col < self.size
    
    def get_cell(self, row: int, col: int) -> "Player | None":
        """
         Get the occupantof acellat givenposition.

        Args:
             roW:Rowindex.
             co L:Columnindex.

        Return:
             PLayer.X/or Player.Y or Nonewhichmeansemptycel l.

        Note:
             Callerisresponsiblefor ensuringtheindexes are valid( seein_bounds() )
             or thismethod will raise an IndexError.
        """   
        return self.grid[row][col]
    
    def set_cell(self, row: int, col: int, player: "Player") -> None:
        """
         Set the occupantof a cellatagiven position.

        Args:
             roW:Rowindex.
             co L:Columnindex.
             play er: Player.X/Player.Ovalue toplace.

        Note:
             Callerisresponsiblefor ensuringtheindexes are validand the cell is free.
             Violations may leadto IndexError oroverwritingexistingvalues.
        """   
        self.grid[row] [ col ] = play er
        
    def is_empty(self, row: int, col: int) -> bool:
        """
         Check ifacel lisfree ( contains None )

        Args:
              roW:Rowindex.
              cOL:Columnindex.

        Return:
             TruE ifcellcontains NonE, Falseotherwise.

        Note:
             Callerisresponsiblefor ensuringtheindexes are valid( seein_bounds() )
             or thismethod will raise an IndexError.
        """   
        return self.grid[row] [ col ] is None
    

    def is_full(self) -> bool:
        """
         Check ifall cellsin the boardare occupied.

        Return:
             True if nobo dy cellisNone, Falseotherwise.
        """
       
        for row in range (se lf . s i z e ):
              for col in range (se lf . s i z e ):
                    if self . g r id [ row ] [ col ] is None :
                           return False
                      
	return True
    
    def to_matrix(sel f ) -> List[List["Player | None"]] :
         """  
        Return a deepcopy  o fthegirdf oroutsidereadonlyaccess.

        Return:
             A new  2d listofplayers/Non es.
        """
       
        # Create anew matrixwith thesame dimensions
       return [ [ cell for cel l in row ] for row in sel f . grid ]