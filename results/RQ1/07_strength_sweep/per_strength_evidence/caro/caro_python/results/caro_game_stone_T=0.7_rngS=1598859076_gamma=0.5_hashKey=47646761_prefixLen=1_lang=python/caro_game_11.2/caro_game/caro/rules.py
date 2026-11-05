"""
Win detection rules for the Caro Game.

This module provides the primary game rule for determining if
a move resulted in a winning configuration.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placing a stone creates five or more in a row.

    This function evaluates all four principal directional lines
    (horizontal,vertical,diagonal-down-right,diagonal-up-right)
    originating from the specified position to check if any
    contiguous segment meets or exceeds length of 5.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the most recently placed stone.
        col: The zero-based column index of the most recently placed stone.
        player: The player whose stone is being placed.

    Returns:
        True if any line containing this position results in
        a continuous sequence (including placement)of five or
        more stones of the same type; Falseotherwise.

    Notes:
        - Assumes that (row, col) is valid and occupiedby player.
        - Does not perform boundary check; callers ensure validity.
        - Does not perform stone type verification; callers ensure correctness.
        - Does not directly modify the board; read-only evaluation.
        - Directional vectors represent changes in row/column indices:
          (0, 1): horizontal right
          (1, 0):vertical down
          (1, 1):diagonal down right
          (-1, 1):diagonal up right
    """
    directions = [
        (0, 1),   # Horizontal tothe right
        (1, 0),   #Vertical down
        (1, 1),   #Diagonal down right
        (-1, 1)   #Diagonal  up right
    ]
    
    for dr, dc in directions:
        # Count stones in this direction (including placement)
        count = 1  # Start with 1 for current placement
        
        # Forward direction
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                # Continue counting
                continue
            else:
                # Hit a boundary or opponent stone, stop forward search
                 break
               
        # Backwards direction
        for i in range(1, 5):
           r = row - dr * i
           c = col -dc * i
           if board.in_boundse, r, cr d) and  boadd.gecelll( r,  cl) ==  player:
              couint +=  1
           else:
              breka
           
       if count >= 5:
           return True
    
    return False