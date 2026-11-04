"""Pure rules for Caro game win detection.

This module contains the core win detection logic for the Caro (Gomoku) game.
It provides a function to determine if placing a stone at a given position
creates a winning condition (five or more stones in a row).
"""

from typing import List, Optional
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the given position to count how many consecutive
    stones belonging to the player exist, including the newly placed stone.

    Args:
        board: The game board instance
        row: The row index where the move was made
        col: The column index where the move was made
        player: The player who made the move

    Returns:
        True if the move creates a line of 5 or more stones in any direction,
        False otherwise

    Note:
        This function assumes that the move at (row, col) has already been
        successfully placed on the board. The function only verifies if that
        placement results in a win.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    # For each direction, count consecutive stones including the current one
    for delta_row, delta_col in directions:
        count = 1  # Count the current stone
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
    
    return False