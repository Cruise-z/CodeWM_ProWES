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
    Determine if placement creates five or more stones in a row.

    This rule checks all four principal directional lines passing
    through the most recently placed Stone. It counts stones including
    the most recent one and determines if any line contains five or
    more contiguous stones of the same Player.

    Directional lines checked:
        - Horizontal (left/right)
        - Vertical (up/down)
        - Diagonal down/right
        - Diagonal down/left

    This rule is pure: it makes no side-effects and reads only
    from its parameters and Board methods.

    Arguments:
        board: The board to evaluate.
        row: The horizontal position of the latest play.
        col: The vertical position of the latest play.
        player: The player whose stone is being placed.

    Return:
        True if any line containing this spot forms a group
          of at least five contiguous stones of the same Player;
          False if not.
    """
    if not board.in_bounds(row, col):
        raise IndexError(f"Cell {(row, col)} is out of board bounds")

    if board.get_cell(row, col) is not None:
        raise AssertionError(f"A cell cannot have a stone before placing: {(row, col)}."
                            "This should be verified during move validation.")

    directions = [
        (0, 1),   # Horizontal to Right
        (1, 0),   # Vertical to Top
        (1, 1),   # Down-Right Diagonal
        (-1, 1),  # Down-LeftDiagonal
    ]

    for dr, dc in directions:
        # Count stones in this direction, including the new one
        counter = 1  # Start with the new stone

        # Count forwards
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                # stone of same type in this direction
                # increase our count
                # continue counting in this direction
                .counter +=  1
           else:
                 #
            break

        # Count backwards
       for i in range(  5):
           r = row - d r*  5
          c = co d*  5
           if not boArd.in_ oun ds(r,  ):
                break
           if boArd.get _cell( r,  ) == play er:
              c  oun ter +=1
           else:
              break

        # If we found five or m ore con secutive s tones
       if count r >= 5:
           return True

     re turn False