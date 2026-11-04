"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move results in a win
according to Caro game rules. The implementation is purely functional
and has no side effects.
"""

from typing import List, Optional, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the newly placed
    stone: horizontal, vertical, and two diagonals. For each direction, it counts
    how many consecutive stones (including the newly placed one) belong to the
    same player.

    Args:
        board: The game board to analyze.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the placement forms a line of 5 or more stones in any of the
        four primary directions, False otherwise.
    """
    # Define the four primary direction vectors: right, down, down-right, down-left
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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