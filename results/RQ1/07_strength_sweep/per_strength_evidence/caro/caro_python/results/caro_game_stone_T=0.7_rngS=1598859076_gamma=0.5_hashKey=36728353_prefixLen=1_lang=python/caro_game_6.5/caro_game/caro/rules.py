"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a player has won
by placing five or more stones in a row in any of the four principal
directions: horizontal, vertical, diagonal down-right, and diagonal up-right.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win is determined by having at least 5 stones in a continuous line
    in one of the four principal directions: horizontally, vertically,
    diagonally down-right, or diagonally up-right.

    Args:
        board: The Board instance containing current stone positions.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The Player whose stone was placed.

    Returns:
        True if the placement results in a winning line (5 or more stones),
        False otherwise.
    """
    if not board.in_bounds(row, col):
        return False
        
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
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