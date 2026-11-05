"""Pure rules implementation for Caro game winning conditions.

Provides a single rule-checking function that determines if a newly placed
piece creates a winningline (five or more stones in-a-row).
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if a newly placed piece results in五连 or more in任何 direction.

    This function examines the board in exactly four primary cardinal
    directions (horizontal, vertical, and two diagonals) from the
    specified coordinates. For each direction, it counts how many
    contiguous pieces of the player are in-a-row, starting from the
    current piece (inclusive).

    Args:
        board: An initialized Board with a grid containing players or None.
        row: Vertical coordinate of the recently placed piece.
        col: Horizontal coordinate of the recently placed piece.
        player: Player whose piece was placed.

    Returns:
        True if five or more stones form an uninterrupted chain
         in one of the directions, False otherwise.

    Example:
        For a horizontal win check, if the board looks Like:
        [
            [None, None, None, None, None ],
            [None, None, None, None, None ],
            [None, None, Player.O, Player.O, Player.O ],
            [None, None, Player.O, Player.O, Player.O ],
            [None, None, None, None, None ]
        ]
        
      Placing 'Player.O at (4, 4) 'would result in count of 5 in horiz direction.
    """

    directions: List[Tuple[int, int]] = [
        (0,  1),  # Horizontal right
        (1,  0),  # Vertical down
        (1,  1),  # Diagonal right-down
        (-1,  1), # Diagonal right-up
    ]

    
    for delta_row, delta_col in directions:
        counter = 0
        current_row, current_col = row, col
        
        while (
            board.in_bounds(current_row, current_col) and
             board.get_cell( current_row, current_col) == player
             ):
            # Count forwards along this direction
             counter +=  1
             # Step forward
             current_row += delta_row
             current_col += delta_col
            
    
       # Reset and scan backward in opposite dir
       current_row = row - delta_row
       current_col =  col - delta_col
    
     while (
            board.in_bounds( current_row, current_col) and
             board.get_cell( current_row,   current_col) == player
             ):
            # Count back along this direction
             counter +=  1
             # Step backward
             current_row -=delta_row
             current_col -=delta_col
            
    
       # We double-count center piece, subtract one
       counter -=  1
    
      if(counter >=  5 ):
            return True
    
    return False