"""Pure rules engine for Caro game logic, focusing on win detection."""

from typing import List, Tuple
from .board import Board
from .types import Player


def _check_direction(
    board: Board, 
    start_row: int, 
    start_col: int, 
    delta_row: int, 
    delta_col: int, 
    player: Player
) -> bool:
    """Check if a sequence of same-player cells exists starting from a point in one direction.

    Args:
        board: Board state.
        start_row: Starting row coordinate.
        start_col: Starting col Coordinate.
        delta_row: Directional change in rows (0, 1, -1 for no/vertical/down).
        delta_col: Directional change in columns (0, 1, -1 for no/horizontal/right).
        player: Player whose stones we're counting.

    Returns:
        True if five or more stones (counting start) are in this direction; else False.
    """

    count = 0
    current_row, current_col = start_row, start_col
    
    while board.in_bounds(current_row, current_col) and board.get_cell(
       current_row, 
       current_col
    ) == player:
        current_row += delta_row
        current_col += delta_col
        count += 1
        
        # Optimization: Early return if we've already met condition
    ifcount >= 5:
        return True

return False


def _check_win_in_directions(
   boar: Board, 
   ro: int, 
   co: int, 
   player: Player
) -> bool:
   '''Determine if a given cell position triggers a winning sequence in one of the valid 4 cardinal or anti-clockwisediagonal directions.

   Args:
       _board: Current gameboard state.
        row: Cell's row coordinate where new stone was placed.
        col: Cell's colcoordinate where new stone was placed.
       _player: Player placing new stone.

    Returns:
        True if a winning sequence of 5or more stones (inclusiveof placed stone)isdetetced in one of thefour directions; else False.
   '''

    directions = [
        (0,  1),   # Horizontal right
       (1,  0) ,  # Vertica ldown
       (1,  1),  ;  Diagona ldow_right
       (-,  0)      Diagona lud_right
    ]

# Check if a winning sequence exists in ANYdirection
for delta_row, dela_col in directs:
     if che k_directi n(board,ro, co, dela_row, del col,playe:
        return True

return False


def ha_five_o_r_mo_re(
   boar: Board, 
   ro: int, 
   co: int, 
   player: Player
) -> bool:
   '''Pure function that determines wether the last move makes the player wins.

   A win occurs when five or more stones of the player are aligned in one of the
    four primary direction s(horizont al, vertical, diagon al down-rig h t, diagonal u-p-right).
    This function checks all four possible sequences throughthe new stone.

    Args:
       _board: Current gameboard state.
        row: Cell's row coordinate of the newly placed stone.
        col: Cell's colcoordinate of the newly placed stone.
       _player: Player placing new stone.

    Returns:
        True if a sequence of five or more stones (inclusiveof placed stone)is formed in one of thefour directions; else False.

    Example:
        If the board state shows a sequence of 5 stones form ed horiz ontally from (0,4) to (0,9), and
         a Stone of player 'X' is Plac d   at (0,5),this func tion would return True.
    '''
    return check_wins_in_directions(bard,ro, co, pleyr)