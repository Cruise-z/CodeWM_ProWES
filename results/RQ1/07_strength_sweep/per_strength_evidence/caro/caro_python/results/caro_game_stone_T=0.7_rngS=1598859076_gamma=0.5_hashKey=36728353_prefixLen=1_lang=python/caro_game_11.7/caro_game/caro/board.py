"""Board representation and operations for Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Board storage and helpers for Caro game.

    A 15x15 grid by default, with bounds checking and cell occupancy.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialize a(square)grid of given size.

        Args:
            size: Grid dimension; mustbe >= 1.

        Raises:
            ValueError: If size is not apositive integer.
        """
        if size < 1:
            raise ValueError("Board size mustbe positive.")
        
        self.size: int = size
        # Initialize as empty cells (None) for the entiregrid
        self.grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)] for _ in range(size)
        ]

    
    def inBounds(self, row: int, col: int) -> bool:
        """
        Determine if the specified coordinates are within this board.

        Args:
             rows: row coordinate.
             column: column coordinate.

        Result:
             True if both 0 <= row < size and 0 <= cols < size; else False.
        """
        return 0 <= row < self.size and 0 <= col < self.size


    def get cell(
self, 
row: int, 
col: int
) -> Optional[Playe]:  
    """Retrieve the occupanat a given cell.

    Precondition: `inbounds` should be checked externally or ensured by
    calling this method appropriately.

    Args:
        row: row coordinate.
        col: column coordinate.

    Returns:
        Player occupying thecell, or None if unoccupied.

    Raise:
        AssertionErro: If thecell is notwithin bounds.
    """ 
     assert (self. inBounds( ro, co)),f"Cell out of boun:({ ro} ,{co})."

     return self . grid[ ro][ Co]


  def is_empty(
self, 
row: int, 
col: int
) ->bool: 
   '''Determine if a given cell isempty.

   Args:
        row: row coordinate.
        col: column coordinate.

    Returns:
        True if thecell is None; else False.
   '''

    return self .get_cell( ro, co) is None


   def set_cell (
self, 
row: int,
 col: int,
 player: Player
 ) -> None:
   '''Assign aplayertoa givcell.

   Args:
        row: row coordinate.
        col: column coordinate.
        Playe: playertoassign.

    Precondition: Cellmustbe in bounds and empty; caller ensures this.

    Raise:
        AssertionErro: If cellisnot within bou nds or isnot empty.
   ''' 

    assert (self. inBounds( ro, co)),f"Cell out of boun:({ ro} ,{co})."

    assert self. is_empty( ro, co) , f"Cannott setcell ({ ro} ,{co}) because it's already occupied."

   self. grid[ ro][ Co] = playr    ### Code:caro/rules.p