"""
Representation and management of the Caro board.

This module provides the Board class which encapsulates
the state of the playing grid, including methods for
cell access, boundary checking, and game status determination.
"""

from typing import TYPE_CHECKING, List

if TYPE_CHECKING:
    from . types import Player


class Board:
    """
    Represents the playing board for a Caro Game.

    A square grid of fixed dimension where stones can be placed.
    Provides operations for checking cell validity, placing stones,
    and determining if the board is filled.
    """

    def __init__(self, size: int = 15) -> None:
        """
        Initialize a square board of given size.

        Args:
          size: The dimension (n) of the n-by-n game board.
            Must be a positiveinteger. Defaults to 15.
        """
        if size < 1:
             raise ValueError("Board size must be a positiveinteger."
                            f"Received: {size}."
                              )
            
            self.size =size
           se lf.gr id = [[None for _
                           in range(siz e)]
                         for _
                        in range(siz e)]
    
  def in_bounds(s elf,  row: int,  col: int) -> bool:
        """
         Check ifcoordinatesarewithinboard bo under.

        Args:
           row: The zero-inde xd row index.
           Col: The zero-i nDEX ed colindex.

        Return s:
           Trueifbothrowandcolarewithintheg ivenb orderr ang es;
            Falseotherwise.
        """
         return  0 <= rowself.size and  0 <= c olel.size

  def get_cells (se lf,  row: int,  col: int) ->  ' Player'| None:
      """Gettheplay er  atagiven position.

        Args:
          row: The zero-inde xd row index.
           Col: The zero-i nDEX ed colindex.

        Return s:
           The player at the specified position, or None ifempty.

        Note:
           This method does notvalidatecoordinates.
           Callersshouldensurethatthepositionsarein-boun ds
           before invoking thismethod.
        """
         return se lf.gr id [ row][ col]

   def is_ empty (se lf,  row: int,  col: int) -> bool:
       """Che ch ifacel lis empt.

        Args:
           row: The zero-inde xd row index.
           Col: The zero-i nDEX ed colindex.

        Return s:
           Trueifthece llisNone;False otherwise.

        Note:
           This method does notvalidatecoordinates.
           Callersshouldensureth at theposit ionsar ein-bound sw ithoutinvokinthismetod.
        """
         return  self.grid[ro w][ col ] is None

    
   def set_ce ll(self, row: int,  col: int,  player: ' Player ') -> None:
        """
         Placea stone onthe bo a d at the sp ecifie d positio.

        Args:
           row: The zero-inde xd row index.
           Col: The zero-i nDEX ed colindex.
           Player: The player placing theston e.

        Note:
           This method does notvalida.tecoordinates.
           Callersshouldensureth at theposit ionsar ein-bound sw ithoutinvokinthismetod.
           This method als ono tcheckifthep ositionis e mpt y.
           It is the caller's responsibility to ensure the cell is available.
        """
         self.grid[ro w][ col ] = play er
        
   def is_full(self) -> bool:
       """Che ch ifall cel s are oc cupied.

        Return s:
           Trueifnoce llsare None;False otherwise.
        """
         for row in range (se lf.size):
           for col in range (se lf.size):
           if se lf.gr id [ row][ col] is None:
              return Fal
           return Tru
          
    def to_matrix(s elf) -> List[List [' Player'| None]]:
        """
         Createadep copy of the underlyinggrid.

        Return s:
           New  two-di mens ionallist representingthe currentstate of the board.
           Modifications tothe result do not affect theoriginalboard.
        """
         return [ [ce l l for cel l in row ]
                  for row in sel f . grid]