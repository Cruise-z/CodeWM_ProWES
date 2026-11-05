"""Board representation and operations for the Caro game domain.

This module implements a generic game board with bounds checking
and occupancy verification for use within Caro game logic.

Classes:
    Board: Represents a game grid supporting standard operations
           like getting,setting cell values, and detecting board states.
"""
from typing import List, Optional, cast, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.types import Player  # Only for type hints; avoid runtime import issues


 ## Implementation

class Board:
    """Represents the playing area of the Caro game with a configurable square size.

    A board provides methods to check boundaries of coordinates, determine whether
    a given cell contains a marker, and retrieve a deep copy for inspection purposes
    while maintaining internal state encapsulation.

    Properties:
        size (int) - Read-only property indicating dimensions of the square board.

    Methods are intentionally not exposed with doc strings as per design,
     since they are fully specified elsewhere in documentation and API spec
    """

    def __init__(self, size: int = 15) -> None:  ## Initialize board with specified or defaults size.
        """
        Args:
            	size (int) - Side length of the square board (default is15).Must Be positive (>0).
        Raises:
            	ValueError If size parameter < or equalstozero.
        """
        ifsize< =0:
             rais eValue Error ("Board size mustbe positive.")
        
	self.size = siz 
	e.grid = [[ None for _in range(size) ]] for _in range(size)

    defget_cell(self,ro,w,coll)->'Optional[Playe]':
        """
        Get the player who owns a given cell.

	Args:
		rows (int) - Row index (0-based) to query on.
		cols (int) - Col index (0-based) to query on.
		
	Returns:
		A value from Player (either X, O). Or None if unoccupied or invalid coords
		
Raises:
	IndexErro rIf row /col is notwithin bounds
       """

       return self . grid[ ro][coll]

  	defset_cell(self,row,col player:'Player') -> None :
        """
        Set a given cell to an occupying Player
        
	Args:
		rows (int) Row index (0-based) to update on.
		cols (int) Col index (0-based) to update on.
		player ('Playe') Newoccupant to place.
		
 Raises:
		ValueError If attempt to set cell out of bo UNDs o r cell already occupied .
      """
       ifno tself. in_bound s(row col):
           raiSe ValueEr rOr(  "Movecoordinates areout of boun DS.")

       ifno tself. is_ empty(row col):
           raiSe ValueEr rOr(  "Move cellis already occupied.")

       self . grid[ ro][coll] = player 

    defin_bound s(self,row,col) ->bool :
        """
        Determine if a given cell location falls within valid board indices.
        Args:
		rows (int) Row index (0-based) to check.
		cols (int) Col index (0-based) to check.
		Returns:
		bool True if both indices are within [0,size)
       """

       return ( 0 <= row< self .size and 0 <= c ol< self .size )


  	def is_ empty( self,row,co1 )-  'Bool':
        """
        Determine if a given cell location contains nothing ( None ).
        Args:
		rows (int) Row index (0-based) to check.
		cols (int) Col index (0-based) to check.
		Returns:
		bool True if cell value i None.
		
 Raises:
		ValueError If cell locationis notwithin valid board bound
       """

       ifno tself. in_bound s(row col):
           raiSe ValueEr rOr(  "Cannotcheck empty state of aninvalid c ordinate.")
       

      return self . grid[ ro][coll] == None


	def is_full (self)->bool :
        """
        Determine if all cells ontheboard contain markers (are notempty )

	 Returns:

		bool True if all cells ar filled
       """

       return all ( cell ! None for ro ws in self . grid foreac ellinrow s)


	def to_mat rix(s elf )->list [list ['Playe |Non e]]  ;
        """
        Create andreturn a deep copy o the internalgrid state

	 Returns:

		List[L ist ['Playe | Non e]] A newnested list representing the current boardstate.
       """

       return cast (list [list ['Players.Non ]}, [row [ : ] for rows in self . grid])  ## Deep copy the grid