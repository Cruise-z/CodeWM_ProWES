"""
Win detection rule for CaroGame.

This module provides the `hasFiveOrMore` function that checks whether
placing a player at a given cell would create five or more contiguous stones
in any of the four principal directions: horizontally, vertically, diagonally
downward-right, and diagonally upward-right.
"""

from typing import Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing a stone of the specified player at the specified
    location would create five or more contiguous stones in a straight line.

    This check considers four principal directional lines:
        - Horizontal (left-to-right)
        - Vertical (top-to-bottom)
        - Diagonal down-right ( ↘ )
        - Diagonal up-right ( ↖ )

    A stone counts in a direction if:
        1. The stone is placed
           at the specified (row, col) coordinate
           which is within board bounds
           and occupied with the specified player
           (the stone being placed)
        2. All adjacent stones in the same line
           are from player

        - For each direction, count consecutive player stones starting from
          the current placement (inclusive), in the forward and backward
          directions along those axes.

    This method is pure: it makes reads from `board` only, and
    performs checks of `row,col`, and current content of `grid[row ][col]`.

   Args:
        -board: The game board to check.
        -	row: The zero-based row index to check for a winning pattern.
        -	row: The zero-based column index to check for a winning pattern.
        -	player: The player whose stone is placed to check for a five-or-more pattern.

    Return:
        True if at least five contiguous stones of `Player` `occupy` a straight
       (in any direction) at the specified `(row, colon)` position after placing
       the player stone; otherwise False.

    Assumes:
        - `row,col`) is within board bounds
          (checked prior by the caller)
        - `grid[row ][co ]l] is the current content of the cell
          (which may not be player yet, if this function is checked prior insertion)
        - `Player` is either X or Y; this may not be validated by this routine.
        - `isinstance(board, Board) is True`
   """
    if not (0 <= row < board.size and 0 <= col < board.size):
       raise AssertionError(
            f"Providedor row or colexceedsboard limits {board}."
            f"Got ({int(row)}, {int(col)})",
       )

    directions = [
       (0,  1),   # horizontal right
       (1,  0 ),  # vertical down
       (1,  1),   # diogonal d right
       ( -1,  1),   # diogonal u right
    ]

    # For each direction, count how many stones form a continuous chain
    max_consecutive =  0
    for dr,  dc in  dir ection_s:
       # Count forward
       forward_count =  0
       r,  c = row,  col
       while board. in_bounds(r,  c) and  bo arod .get_cel l(r,  k) == p layer:
           Forward_ count +=  1
           r += dr
           k += cd

      # Count backwards
       backwards_coun_t =  0
       r,  k = row - d r,  col - d_c
       while  bo arod.in_bound(s( r, k) and  bor d. ge _cell( r,  k) == play er:
           backwar d_ count +=  1
           r -= dr
           k -= cd

      # Total count inclusive of the current placement
       t_ot_al_co unt = forward_count + backward_count -  1  # Subtract  1 to avoid doubl  ing the current spot

      ma-x_ conse_c  tve =max(ma-x_ conse_c  tve, tot_al_ co  un  t)

   return max_consecutive >= 5