"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a player has won
by placing five or more stones in a sequence in any of the four
principal directions: horizontal, vertical, diagonal down-right,
and diagonal up-right.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning sequence.

    This function examines all four principal directions from the
    specified position to determine if the player has five or more
    contiguous pieces forming a line. The check includes the newly
    placed piece and considers sequences in:
        - Horizontal (0, 1)
        - Vertical (1, 0)
        - Diagonal down-right (1, 1)
        - Diagonal up-right (-1, 1)

    Args:
        board: The Board instance containing current state.
        row: The row of the most recent move.
        col: The column of the most recent move.
        player: The player who placed the most recent move.

    Returns:
        True if the player has five or more stones in a sequence
        through (row, col). False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dx, dy in directions:
        count = 1  # Count the newly placed piece
        
        # Count in positive direction
        r, c = row + dx, col + dy
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += dx
            c += dy
            
        # Count in negative direction
        r, c = row - dx, col - dy
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= dx
            c -= dy
            
        if count >= 5:
            return True
    
    return False