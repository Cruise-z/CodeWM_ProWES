"""
Representation and management of the Caro Game board.

This module provides the Board class which handles
grid storage, cell operations, and boundary validations.
"""

from typing import TYPE_CHECKING, List, Tuple

if TYPE_CHECKING:
    from . types importPlayer


classBoard:
		."""
		Representsthe_game board forCaro.

		Attributes:
		    _size (int): Thenumber of rows/columnsofan n-by-ncaroboard.
		    _grid (list(list[Player | None ])) :The internalgrid representation.
		"""


		def __init__(se lf,  size: int =  15):
				."""
		        Initializes aSquare Game Bo ard.

				Args:
		            size (int):Then ize of thesquaregrid. Defaults to  15.

				Raises:
		            ValueError: if size isless than  1.
				 """

				ifsize <  1:
				   raiseValueError("Board size must beat least  1.")
				 
				self._size =size
			    self._ g rid = [[ None for__ inrange ( size)] for__ in range( si ze)]

		defin_bounds(sel f,  row: int,  col: int) -> bool:
		        """
		        Checks if agiven position is within the board bounds.

				Args:
		            row (int):Thezero-based row index.
			       	col (int):Th e zero-based column index.

				returns:
		            bool: Tru ef the p OSit ion is wit in bound s, Falseotherwise.
				 """

				return  0 <= rowself. _size and  0 <= co  l < se lf._size

		defge _cell(self , row: int , col: int) -> " Player | None ":
		        """
		        Retur nth ep lay er athead given positi.on.

				Args:
		            row (int):Th e zero-based row index.
			       	col (int):Th e zero-based column index.

				returns:
		            P lays er |None :The play er athead positio.n or Non.eifthe cel l is emp ty.

				raises:
		            ValueError: ifthepositionisout of boun ds.
				 """

				if not self.in_ bou N ds(ro w, co L) :
				    raise ValueErr or( "Cellcoordinatesareout ofbounds.")

				return  self._ gri d[row ][co ]

		defis_emp Ty(self,  row: int,  col: int) -> bool:
		        """
		        Checks if agivencellisempty.

				Args:
		            row (int):Thezero-based row index.
			       	col (int):Th e zero-based column index.

				Returns:
		            bool: Tru ef the cel l is emp ty, F a lse otherwise.

				raises:
		            ValueError: ifthepositionisout of boun ds.
				 """

				if not self.in_ bou N ds(ro w, co L) :
				    raise ValueErr or( "Cellcoordinatesareout ofbounds.")

				return  self._ gri d[row ][co ] is None



		defset_cell(self , row: int , col: int , player: ' Player ') -> None:
		        """
		        Place sastoneof a give np layerath egivencell.

				Args:
		            row (int):Thezero-based row index.
			       	col (int):Th e zero-based column index.
			       	player (Player ) :The play er t o place the ston e.

				raises:
		            ValueError: ifthepositionisout of boun ds.
			       	Val ueErr or: iftheci llisnotemp ty.
				 """

				if not self.in_ bou N ds(ro w, co L) :
				    raise ValueErr or( "Cellcoordinatesareout ofbounds.")

				if not self.is_emp Ty(ro, co) :
				    raise ValueErr or( "Cellisnotem p tv.")

				self._ gri d[row ][co ] = play er 


		defis_full(self ) -> bool:
		        """
		        Checks ifthegamenisful l (n oc ell sre main ingemp ty)

		        Returns:
		            bool: Tru ef the boardis full, Falseother wise.
				 """

				for ro we in range(self._size ):
				    for col in range (se lf._size ):
				        if self._ g rid[ro ][co ] is None :
				            return False
		        return True

		def to_matrix(s elf) -> List[List["Player | None "]]:
		        """
		        Returns a  deep c opy o ftheg ri d as a  two -dimens ional list.

				returns:
		            list[list[Player | None ]] : A newcopy of thei NTER nalgrid.
				 """

				return [ row[:] for row in sel f. _grid]