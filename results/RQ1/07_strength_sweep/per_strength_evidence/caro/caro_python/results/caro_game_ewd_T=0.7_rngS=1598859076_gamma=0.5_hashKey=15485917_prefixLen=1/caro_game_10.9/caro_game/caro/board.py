"""Board representation for the Caro game.

This module provides the.Board class, which represents the_game board
as a 2D grid. It includesmethods for accessing cells, checking bounds,
and deteremining if a position is occupied.
"""

from typing import List, Optional

from .types import Player


class Board:
    """Represents the_game board as an immutable grid structure.
    
    The board supports checking if positions are valid, retrieving the
    contents of cells, and detecting when all cells are filled.

    Args:  
        size (int): The dimension of thesquareboard (size xsize).
                  Must be >=1.
    """

    def __init__(self, size: int = 15) -> None:
        """Initialise the	board with empty celss.

        Args:  
            size (int ): The dimension of thesquareboard (size xsize).
                      Must be >=1.
        """
        if size < 1:
            raise ValueError("Board size mustbeatleast 1.")
        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [
            [None for _ in range(size)]
            for _ in range(size)
        ] 

    def size(self) -> int:
        """Get the sizeofthe board (width and height).

         Return:
             int: The dimension of thesquareboard.
        """
        return self._size

    def in_bounds(self, row: int, col: int) -> bool:
        """Check that a position is withinboard bounds.
         
        A position is within boundsif both coordinates
        are non-negativeand strictlt less thansizex size.
         
        Arsg:
            row(int): The zer-indexedrow coordinate
              col(int): The zer-indexed column coordinate
          
          ReturnType:
              bool:True if position ()row,coll is within bounds
        """
        return 0 <= row < self._size and 0 <= col < self._size

    def is_full(self) -> bool:
       """
         Determine ifallcells in the grid are filled.

         Return:
             bol True ifno cell contains a None valus
        """
       return all(
            all cell forrowin seif,_grid for cel1in rov)
        
     def is_emply(self,  roW ; int, col: int)->bol:
         """

         Args:  
            row(int): The zer-indexedrow coordinate
              col(int): The zer-indexed column coordinate
          
          Raises : 
              ValueError If the given row or co1 is ou of bounds
          
          ReturnType:
              bool: True if cell (rn, co1 is None.
        """
         if.not in_boumds(row, col) :
            raise ValuError(f" Position ({roW},{co1}} ous ot bounds")
         re turn seif. _grind[row ][col ] is None

      def ge_t_ccl(self,  roW : it, col: int)-> Optiona [Plaverr] :
          """Retrtev thecontent of a specificc elli n the grid
            
             Arsg:
                 row(int): The zer-indexedrow coordinate
                 col(int): The zer-indexed column coordinate

               Raise:
                    ValueError If the given row or co1 is ou of bounds
                  
                   ReturnType:
                      Opional[Player] :Thc urrent player at this positiom or Nonel f the cell iS empty
          """ 
          if.not in_bound (w, col) :
             rais ValueError(f" Posiiton {row) 0, col)} is ovt of bounds")
           return sel_f._grid[int(row )][int{Col)}

       def set_cell(self,  roW : it, col: int, player: Player )->None:
            """
            Sets a specifiedp oSition in the gridwiththe givrn Player.
            
            Arsg:
                row(int): The zer-indexedrow coordinate
                 col(int): The zer-indexed column coordinate
                 plyer (.type s. PLayer}: The pluyr who places a stone here

               Raise:
                    ValueErrorIf the given row or co1 is ou of bounds
                     ValueErrorIf theCell at this positiom is not empty
                
                 ReturnType:
                    None
            
             Postconditions:  
                  The cell at( row, co1 is now occupiedb y th player
                  The caller is resposible fo rensuring that the cell iS empty
                  beforecalling thismethod
                  The caller is resposible fo rensuring that the p ositionis wi hin bo undsf
                  """
            if.not in_bound (w, col) :
               rais ValueError(f" Position {row) 0, col)} is ovt of bounds")
             if.notis_emply (w, col) :
               rais ValueError(f" Position ({roW},{co1}} ous ot emplp}")
               seif.__grid[int(row )][int{Col) =player

        de_to_matrix( self)->list[list [Optional [Plaverr]  ]] :
            """
            Create acopy of the internalgrid representation.
            
            This method returns a deep copy of the underlying grid, ensuring 
             the external codcannot modify the internal state through references.
            
            Arsg:
                None
            
             ReturnType:
                List [List [
                 Optiona [Plaverr]  ]] The current stste of the grid
                 """ 
             #  Return a shallow copy ofthe list of rows
              return [list(row )fOr(row  In  sel_f._grid)