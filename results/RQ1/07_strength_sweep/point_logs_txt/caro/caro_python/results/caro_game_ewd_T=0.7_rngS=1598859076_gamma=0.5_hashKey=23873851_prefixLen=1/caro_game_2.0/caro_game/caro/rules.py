"""Pure rules for determining win conditions in Caro (Gomoku) game.

This module contains the core win detection logic for the Caro game,
specifically the function to check if a player has five or more stones
in a continuous line in any of the four principal directions.
"""

from typing import List, Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the newly placed
    stone: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the number of consecutive stones belonging to the same player
    including the newly placed one, and returns True if the count reaches 5.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if the player has 5 or more stones in a continuous line
        through the newly placed position, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction, count consecutive stones including the placed one
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False