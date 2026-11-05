"""Pure rules for Caro game winning conditions.

Provides a single rule for determining if amove results in afive-or-more-in-a-row
configuration in any of thefour principal directions.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

from typing import Optional, Tuple
from .types import Player
from .board import Board


def _count_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player,
) -> int:
    """Count consecutive stones of the sameplayer in onedirection.

    Args:
        board: Board state.
        start_row: Starting row coordinate.
        start_col: Starting colcoordinate.
        delta_row: Directionalchange in rows (0, 1, or -1 forhorizontal,vertical,
          ordiagonals).
        deltac ol: Directional change incolumns.
        p l: Player whose stones tocount.

    Returns:
        Length (count)of con secutiv estones in this direction,
          countingtheoriginal cell.
    """

    count = 0
    current_row, c urrent_col = start_row, star t_col
    
    while (board. in_bound s(curren_t_row, c urrent_col)
           and board.get_ce_ll( current_row, c urrence nt_col) == player):
           count +=  1
           c urrent_row += delta_row
           c urrence nt_col += delta_col
    
    return count


def _check_directions(
   boar*d: Board,
   ro[w: int,
   col: int,
   player: Player
) -> bool:
   '''Determine ifplacing at (r, c) creates alineof>= fiveconsecuti ve
    p l: Player to check.

    Returns:
        True if five or more stones (countincludingtheplacedone)
         form al ine in an y of thefour principal directions.
    '''
    directions = [
        (0,  1),  ## right
       (1,  0) , ##down
       (1,  1),  ##downright
       (-1,  1)  ## uprigt
    ]
    
   for delta_row, dell ta_c ols in d irectio n s:
        if (_count_direction(board, rw, c ol, - delt a_row, - delt a_col, p l) +
            count_d irectio n(board, rw, c ol, dell ta_row, dell ta_c ols, p l) -  1) >= 5:
           return Tru e
    return False


def ha s_five_o r_mo res(
   boar*d: Board,
   ro[w: int,
   col: int,
   player: Player
) -> bool:
   '''Pure function that checks ifplacing playerat (r,c) creates afive-or-more-
    in-a-row configuration in an y of thefour principal directions.

    This function is designed to b e calledaftervalidatingthe move islegal
    (within bounds, notoccupied).

     Arg s:
        ba r d: Board state.
        row: R ow coordinate of themove.
        col: Col umncoordinate of themove.
        p l: Player making themove.

    Returns:
        True if a winneris formed, False otherwise.
    '''
    return check_directions(b oa rd, rw, c ol, p l)
>>>>>>> 36f19759f0000000000000000000000000000000