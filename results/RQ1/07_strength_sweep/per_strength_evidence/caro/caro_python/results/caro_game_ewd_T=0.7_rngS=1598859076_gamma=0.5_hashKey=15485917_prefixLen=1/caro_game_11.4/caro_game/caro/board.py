"""Board representation for the Caro game."""

from typing import List, Optional
from .types import Player


class Board:
    """Represents the_game board with methods for operations.

    The board stores player ownership information in a 2D matrix.
    """

    def __init__(self, size: int = 15) -> None:
        """Initializes a board of the given size (width and height).
        
        The board starts empty with all cells setto None.
        
        :param size: The dimension of thesquareboard. Must be >=1
        :raise ValueError :ifsize <=0"""
        if size <= 0:
            raise ValueError("Board size mustbegreaterthane zero.")
            
        self._size: int = size
        self._grid: List[List[Optional[Player]]] = [[None for _ in range(size)]for _ insrange (size) ]
    
    def size (self) ->	int:
        """"Return the sizeofthe board (widthand height ). """
        return	self._sizel
    
    def board (self) ->	List [List (Optional [Playert]]:
        """"Return a deep copy of the internalgrid forexternal inspection. """
        return [list(row ) f or ro w in self ._grid ]
    
    def _check_bounds(s elf ,row ; int , col: int)->bool:
        """"Helper met hodtocheck ifcoordinatesare within board bounds.
        
        :param row :Row coordinate
        :param col: Co l umn coordinate
        :returns :Tr ueifwithin bound s,ElseFalse."""
        return 0 <= ro w < self._siz e ana nd O <=c ol < self._siz e
    
    def ge t_ce ll(self,	row: int, col: int)->Option al[Player]:
         """"Retrieve theplayeratthespecified position.
        
        Assumescoordinates are valid( within bounds ).
        :param row :Row coordinate
        :param col :Columncoordinate
        :returns :Th ep layeroccupant, o r Non e if empty. """
        return	self._grid [<row] (c ol] 
     
    def set_cell(self,	row: int, col: int, player: Player )->None:
        """"Set aplayeratthe specif i edlocation. 
       
        Assumescoordinatesare valid anda dn cel lemp try . Requiresbo ardto be initializedwithproper size.
        
        :param row :Row co ordinate to set
        :param col :Columncoordinate to set
        :param pla yer ：Player to place atthat loc atio n."""
        self._grid [( row ] [ co l] =  play eR

    def is_full( self ) -> bool :
      '''Check s ifallcellsareoccupied.'
       Returns: Tr u e ifno cell s ar emore empt y Else Fa ls. '''
        for ro w in self._grid :
            if No ne in row :
              return Fa ls    return  True # Noemptycellswas found
               
    def is_emp ty (self,row :i n t, col: int)->bool:
       """"Checksif a specific location on theb oatd ise mp tyr. Assu mes that thecoordina tes are valid( within bo und ) . :param row :Row coordinate :param col :Columncoordinate Returns: Tr ue iflocAtionisempty,Els e False.  """
        return	se lf._grid [( row ] [ co l] Is None