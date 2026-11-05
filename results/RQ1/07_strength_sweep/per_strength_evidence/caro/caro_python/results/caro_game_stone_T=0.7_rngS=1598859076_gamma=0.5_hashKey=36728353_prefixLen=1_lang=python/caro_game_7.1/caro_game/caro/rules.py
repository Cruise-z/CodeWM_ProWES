"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game, specifically checking for five or more stones
in a row in any of the four cardinal directions.
"""

from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line of 5+.

    This function examines the board in four primary directions:
    - Horizontal (right)
    - Vertical (down)
    - Diagonal down-right
    - Diagonal up-right

    Args:
        board: Board instance containing the current state.
        row: Row index (0-based) where the player is being placed.
        col: Column index (0-based) where the player is being placed.
        player: Player (Player.X or Player.O) being placed.

    Returns:
        True if the placed stone results in a line of 5 or more stones
        in any of the directions; False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # Count consecutive stones (including current position)
    for delta_row, delta_col in directions:
        count = 1  # Start with the placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        # Win condition: 5 or more stones in a line
        if count >= 5:
            return True
    
    return False