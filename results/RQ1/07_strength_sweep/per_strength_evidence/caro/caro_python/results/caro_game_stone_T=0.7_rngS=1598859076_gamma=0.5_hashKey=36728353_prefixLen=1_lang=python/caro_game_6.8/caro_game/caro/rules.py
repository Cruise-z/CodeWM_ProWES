"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule is that a player wins by having
five or more stones in a row, horizontally, vertically, or diagonally.
"""

from typing import List, Optional, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    This function checks all four primary directions from the placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the total number of consecutive
    stones (including the newly placed one) in each direction and returns
    True if any direction contains 5 or more stones.

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who placed the most recent stone.

    Returns:
        True if the player has five or more stones in a row through
        the newly placed stone, False otherwise.
    """
    # Define the four directional vectors: (row_step, col_step)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    # Count in each direction
    for delta_row, delta_col in directions:
        count = 1  # Start counting with the placed stone
        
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
            
        if count >= 5:
            return True
    
    return False