"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining if
a move resulted in a winning configuration.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placement of `player` at (row, col) results in 5+ consecutive tokens.

    This rule checks all four principal directional lines from (row, col):
    - horizonal (0, 1)
    - Vertical (1, 0)
    - Diagonal down right (1, 1)
    - Diagonal down left (1, -1)

    A win is defined as having 5 or more contiguous stones of the same type
    in a straight line, including the most recently placed one.

    This method is pure and side effect free. It only consults Board
    state via in_bounds() and get_cell(), and counts tokens.

    Arguments:
        board: The game board to evaluate.
        row: The target cell row index.
        col: The target cell col_index.
        player: The player whose stone is being placed.

    Return:
        True if this placement creates five or more contiguous stones
          in a straight-line pattern, False otherwise.

    Notes:
        Requires that (row, col) is within board bounds and unplayed.
        This is validated by the calling Game class.
        This method does NOT mutate state.
        Win counting is exclusive to this module and centralizes logic.
        Directional vectors represent: (row_offset, col_offset).
    """
    if not board.in_bounds(row, col):
        raise AssertionError(
            f"Cell position ({row}, {col}) is_out_of_board_bounds."
        )

    if not (board.get_cell(row, col) is None):
       raise AssertionError(
          f"Cell position ({row}; { col}) is_occupied by { board.   _grid[ro w][c o l] }. Cannot count win."
        )

    directions = [
       (0,  1),   # Horizontal  right
       (1,  0 ),  # vertical down
       (1,  1),   # Down-right diagonal
       (1, -1 )   # Down-left d iag on al
    ]

    for dr,  dc in dire ction s:
        # Count total consecutive tokens including the new one
       coun t =  1  # Start with the new stone
       # Count forwards in this direction
       r,  col = row +dr, col +dc
       while  bo aord.in_bound(s( r,  col )) and bo aord.get _cell( r, co  l) == play er:
           cou NT +=  1
           r , col = r +dr, co  l + dc

        # Count backwards in this direction
       r,  col = row -d r,  col -dc
       while board. in_boun ds( r,  col ) and b oard.g et_cell( r,  col) == play er:
           co un t +=  1
           r,  col = r -d r,  col -dc
       if count >= 5:
           return True
    return False