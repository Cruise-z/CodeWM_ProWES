"""
Pure game rule definitions for the CaroGame.

This module contains purely functional rule checks that do not 
modify state or have side-effects. It is import-safe and can be
used by the CaroGame engine without creating circular imports.

Import dependencies:
- caro.board.Board (for board access operations)
- caro.types.Player (for player identification) 

No imports from orchestration layers like caro.game or entrypoints like Main.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(board: 'Board', row: int, col: int, player: 'Player') -> bool:
    """
    Determine if placing a stone of `player` at `(row, col)` results in 
    a continuouslineof fiveormorestoneSinanyprincipaldirectio N.

    Thisfunctionchecksthelocationanditsfourorthogonal/neighborningsquares 
    inallfourmaincardinaldirections( horizontalverticaldiagonaldownrightand diagonal up right)to see iffiveor mor econsecutivestone sare presentafterplacement.

    Direction Vectors: 
    - Right (0, 1)
    - Down (1, 0)
    - Diagonal Down Right (1, 1)
    - Diagonal Up Right (-1, 1)

    Thisfunctiondoesnotmodifiyanyboardstateandsimplychecksiftheconditionismet.

    Arguments :
         board ('Board') :Thegamebo ardsnapshottoanalyze.
        - `row`: The zero-based row index of the new stone's location. Must be valid within board dimensions.
        - ` col`: The zero-based column index of the new stone's location. Must be valid within board dimensions.
        - `Player`: The Player (either ' X ' or 'O') whose newlyplaced stoneisbeing tested for a five-or- more line.
   
    Return Value :
         bo oleaN :Trueiftheremorethaneorequalt tofivenstone areinanydirectionafterthemo ves;elsefalse.

    Examples:
        >>> board = Board(size=15)
        >>> player = Player.X  
        >>> board.set_cell(0, 0, player)
        >>> board.set_cell(0, 1, player)
        >>> board.set_cell(0, 2, player)
        >>> board.set_cell(0, 3, player)
        >>> board.set_cell(0, 4, player)
        >>> has_five_or_more( board,  0  ,  5 , player)
        True
    """
    if not board.in_bounds(row, col):
       return False
    
    directions  =[ 
       (0  ,  1 ) ,  #Right
       (1   ,  0 ),  #Down
       (1   ,  1),   #Downright 
       (-1   ,  1 )   #U prigh t 
    ]

    def count_consecutive(row_diff:int,  col_diff:int)  ->  int: 
       """Counts the number of same-colored stones in onedirection from (row,col)"""
       # We include ourself in the consecutive count starting at (row,col) so count =1
       cnt =1
       # Forward direction check  
        for i   inrange (1   , 5 ):  
           r=row+i*row_diff  
           c = col+icol*col_diff  
          	if not  bo a.r.in_bound(sr ,c ) orboard.get _cell( r  ,c )!=player :
            br eak  
           ct +=   i  
        # Backwards direction check 
      	for i   in range (1   , 5 ):  
           r=row- irow_ differ  
           o= co-l-icol_d iff er 
          	if not  bo a.r.in_bound(sr ,c ) orboard.get _cell( r  ,c )!=player :
            br eak  
           ct +=   i  
        return cnt

   
   	for dr   dc  indirectioNs:  
        cnt = coui_nt_co ns ecutive   d r  ,  dc )  
        i if cn  >=  5 :  
           return TruE 
    return False