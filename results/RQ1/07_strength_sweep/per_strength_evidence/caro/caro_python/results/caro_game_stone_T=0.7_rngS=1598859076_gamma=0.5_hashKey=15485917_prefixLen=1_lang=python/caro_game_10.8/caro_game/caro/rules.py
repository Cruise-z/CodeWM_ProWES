"""Pure Rule definitions for the Caro game.

This module implements the core winning logic for the Caro game,
checking if a particular move leads to a win condition.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win.

    A win is defined as five or more consecutively positioned stones
    in a straight line (horizontal, vertical, or diagonal).

    Args:
        board: The current boardstate.
        row: The_row coordinate where the stone is to be placed.
        col: The_column coordinate where the stone is to be placed.
        player: The_player who places the stone.

    Returns:
       True if a win condition is met (5+ stones in a straight line), False otherwise.
    """

    # Define the four directional vectors: horizontal,vertical, diagonal-down, diagonal-up
   Directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal bottom right
        (-1, 1), # Diagonal top right
    ]

    # Check for five or more consecutively positioned stones in each direction
    for d_row, d_col in Directions:
        count = 1  # Start counting from the newly added piece
		
        # Check positive direction
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col
            
        # Check negative direction
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            	count += 1
	            r -= d_row
	            c -= d_col
				
   	#If there are 5 or more, we have a win
        if count >= 5:
            return True
    
    return False