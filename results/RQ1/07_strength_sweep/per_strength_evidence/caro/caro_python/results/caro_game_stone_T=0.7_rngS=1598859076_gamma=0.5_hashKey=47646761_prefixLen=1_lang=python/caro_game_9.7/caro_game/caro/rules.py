"""
Pure game rule functions for determining if a player has formed 
a winning sequence after placing a stone on the board.

This module provides the `has_five_or_more` function that checks
if placing a player at the specified position creates five or more 
contiguous stones in a straight line in one of four principal
directions (horizontal, vertical, diagonals).
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.board import Board
    from.caro.types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if player has formed a continuous sequence >= 5 stones
    in one of four principal directions upon placement at (row, col).

    This check counts all adjacent stones of the same type in four
    directions: horizontally (left/right) , vertically (up/down), 
    and along two diagonals (downright and upright). It includes
    the just played stone in the length counter.

    Directional vectors:
        - Right: (0, 1)
        - Down: (1, 0)
        - Diagonal down right: (1, 1)
        - Diagonal up right: (-1, 1)

    This method is pure and side effect free.
    

    Examples:
        >>> from.caro.types import Player
        >>> from.caro.board import Board
        >>> board = Board(15)
        >>> board.set_cell(0, 0, Player.X)
        >>> board.set_cell(0, 1, Player.X)
        >>> board.set_cell(0, 2, Player.X)
        >>> board.set_cell(0, 3, Player.X)
        >>> board.set_cell(0, 4, Player.X)
        >>> has_five_or_more(board, 0, 5, Player.X)
        True

        >>> board.set_cell(0, 5, None)
        >>> board.is_empty(0, 5)
        True

        >>> board.is_empty(0, 5) and len([(0, 5, 5, 5, 5)] or []) == 5
           and all(board.get_cell(0, i) == Player.X for i in range(4)) is True
           and all(board.get_cell(i, 5) ==Player.X for i in range(4)) is True
           and all(board.get_cell(i, 5) ==Player.X for i in range(4)) is True
           and all(board.get_cell(i, 5) ==Player.X for i in range(4)) is True
    """

    
    def count_continuous(r: int, c: int, dr: int, dc: int) -> int:
        """Counts consecutive same-colored stones including (row, col). """
        # Start counting from (row, col) inclusively
        # Count backwards in the opposing dir
        cnt = 1  # Count the new stone
        # Count forwards in the same dir
        nr, nc = r + dr, c + dc
        while(board.in_bounds(nr, nc) and
              board.get_cell(nr, nc) == player):
           nr += dr
           nc += dc
           cnt += 1
          
        # Count backwards in the oppdir
        nr, nc = r - dr, c - dc
        while(board.in_bounds(nr, nc) and
              board.get_cell(nr, nc) ==player):
           nr -= dr
           nc -= dc
           cnt += 1
           
       return cnt
    
    directions = [
       (0,  1),   # Horizontal  right
       (1,  0 ),  #Vertical    downward
       (1,  1),   # Down-right diagonal
       (-1,  1) ] # Upper-right diagonal

   
    for dr, dc in directions:
        if count_continuous(row, col, dr, dc) >= 5:
           return True

   
    return False