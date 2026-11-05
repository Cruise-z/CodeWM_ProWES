"""Pure rules implementation for the Caro game.

This module contains pure functions that define the win condition for the Caro game.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to determine if the newly placed
    stone connects to form a sequence of five or more stones.

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a sequence of 5 or more stones exists in any of the four
        principal directions, False otherwise.
    """
    # Define the four directional vectors (dr, dc)
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction (dr, dc)
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc
            
        # Count in negative direction (-dr, -dc)
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False