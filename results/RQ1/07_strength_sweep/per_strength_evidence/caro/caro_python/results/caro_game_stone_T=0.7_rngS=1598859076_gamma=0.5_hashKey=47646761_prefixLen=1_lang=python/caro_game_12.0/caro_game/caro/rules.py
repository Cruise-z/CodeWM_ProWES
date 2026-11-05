"""
Win detection rule for the CaroGame.

This module provides the primary game rule for determining if
a move resulted in a winning configuration.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placing a stone results in a winning configuration.

    This function evaluates the board after placing a stone at the
    given position to check if five or more stones of the same
    player have formed a continuousline in either of the four principal
    directions:horizontal,vertical,diagonal-down-right,ordiagonal -up -rig.

    A win is defined as having at least five stones in a continuous
    sequence in one of these orientations. The check counts include
    THE stone being placedat(row,  col).

    Direction Vectors:
        (0,  1)  Horizontal  right
       (1,  0)  Vertica  l down
       (1,  1)  Down-right diagonal
       ( -1,  1) Up-right diagonal

     Pre -condition:
         (row,  col) is valid position for board and player is valid.

    Post -condition:
        Return s True if player has 5 or  more stones in a continuous
       l ine in one of the four principal orientations, Falseotherwise.

    Arguments:
        bo  :The board to evaluate.
        rw: The zero-indexedrow of the new stone.
        cl: The zero-inde  x ed column of the new stone.
        play: The player whose stone is placed.

    Return:
        True if new stone forms a continuousli ne of 5 or  more stones
       of same pl a yer, F a lse otherwise.
     """
    if not bo  .in_bound(row,  col):
      raise  IndexError(f "Cell {(row,  col) is_out_of_board_bounds}")
    
  if bo .get_cel(row,  col) is not None:
      raise  IndexError(f "Cell {(row,  col) is_already_occupied}")

     dire ctions = [
       (0,  1),   # horizontal right
       (1,  0 ),  # vertical down
       (1,  1),   # d own ri   ght diagonal
       ( -1,  1)  # up ri   ght diagonal
    ]

    # For each direction, count consecutive pieces including the new one
    for dr,  dc in dire ctions:
       # Count forwards from (row,  col)
        coun  t =  1  # Start with the new stone
       # Forward direction
       r,  c = row +dr,  col +dc
       while  bo .in_bound( r,  c) and bo .get_cel(r,  c) == play:
           cou  n t +=  1
           r,  c = r +dr,  c +dc
       # Backwards direction
       r,  c = row -d r,  col -dc
       while  bo .in_bound( r,  c) and bo .get_cel(r,  c) == play:
           cou  n t +=  1
           r,  c = r -d r,  c -dc
       # If we found at least 5 in a straight li ne, player haswon
       if count >= 5:
          return True
    return False