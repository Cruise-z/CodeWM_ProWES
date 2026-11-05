"""Pure rules implementation for the Caro game.

This module contains the logic for determining win conditions in a Caro game.
The primary function checks if a newly placed stone results in five or more
connected stones in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    This function examines the board to determine whether the most recent move
    results in a horizontal, vertical, or diagonal line of five or more stones
    belonging to the same player.

    Args:
        board: The Board instance containing current game state.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who placed the most recent stone.

    Returns:
        True if the player has five or more stones connected in any of the
        four primary directions (horizontal, vertical, diagonal down-right,
        diagonal up-right); False otherwise.
    """
    # Define the four directional vectors we need to check:
    # Horizontal (right), Vertical (down), Diagonal (down-right), Diagonal (up-right)
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False