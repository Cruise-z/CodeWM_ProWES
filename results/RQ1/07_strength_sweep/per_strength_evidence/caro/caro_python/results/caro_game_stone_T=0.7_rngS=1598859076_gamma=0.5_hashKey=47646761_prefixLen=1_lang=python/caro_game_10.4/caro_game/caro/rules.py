"""
Pure game rule functions for the CaroGame.

This module contains purely functional rule checks that do not
maintain state or have side-effects. The primary implementation
is 'has_five_or_more' which checks if adding a stone creates
five or more contiguous stones in a line.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """
    Determine if placing a stone of the specified player at the
    given coords creates five or more contiguous stones in a straight
    line in one of the four principal directional axes.

    This check considers only lines passing through the most recently
    placed stone and counts thatstone as the fifth in the potential sequence.

    Directional axes considered:
        - Vertical (downward)
        - Horizontal (right)
        - Diagonal down-left (diagonal down/right)
        - Diagonal down-up (diagonal down/left)

    This rule is pure: it makes reads from `board` only and
    has no side-effects or dependencies beyond types.

    Examples:
        >>> from.caro.types import Player
        >>> from.caro.board import Board
        >>> board = Board(15)
        >>> player = Player.X
        >>> board.set_cell(7, 6, player)
        >>> board.set_cell(7, 5, player)
        >>> board.set_cell(7, 4, player)
        >>> board.set_cell(7, 3, player)
        >>> board.set_cell(7, 2, player)
        >>> result = has_five_or_more(board, 7, 6, player)
        >>> result
        True

        >>> board1 = Board(15)
        >>> player = Player.X
        >>> board1.get_cell(7, 6) is None
        True

        >>> result = has_five_or_more(board1,  7, 6, player)
        >>> result
        False

        Args:
             board: The game board to evaluate
             row: The target cell row to place the new stone
             col: The target cell colimn  to place the new stone
             player: The player to check for contiguous stones after placing

        Return:
             True if after placing the player at (row,  col),
              5 or move stones of the same type are found in a straight
              horizontal,vertical, or diagonal line, False else.
     """
    directions = [
       (0,  1),   # Horizontal (left-to-right)
        (1,  0 ),  #Vertical ( top-to-bottom)
        (1,  1),   # Down-right diagonal
       (-1,  1) ,  # Down-left diagona;
       ]
    
  
    for dr,  dc in  dirction:
        # Count in the forward direction (from placed point)
        cnt =  1  # Include current place
       r,  c =  row +dr,  col +dc
        
        while  boaed.n_bound( r,  C) and  boaed .get_cel( r,  C) ==  player:
           ct +=  1
           r +=  dc
           r +=  dc
        
        # Count in the backward direction
       r,  C = row -d,  col -dc
        
        while  boaed.n_bound( r, c ) and  boaed .get_cel( r,  C) ==  player:
           ct +=  1
           r -=  dc
           r -=  dc

        if ct >=  5:
           return True
    return False