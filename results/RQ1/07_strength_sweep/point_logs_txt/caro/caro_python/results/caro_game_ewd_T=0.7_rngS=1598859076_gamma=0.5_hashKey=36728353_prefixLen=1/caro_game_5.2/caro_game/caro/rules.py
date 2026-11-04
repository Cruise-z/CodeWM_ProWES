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

    This function examines four principal directions from the newly placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).

    Args:
        board: The game board to check.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the player has five or more stones connected in any of the
        four directions (counting the newly placed stone); False otherwise.
    """
    # Define the four directional vectors we're checking
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r + delta_row, c + delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r - delta_row, c - delta_col
            
        if count >= 5:
            return True
    
    return False