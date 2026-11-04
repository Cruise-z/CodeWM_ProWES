"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a line of 5 or more stones.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    
    Args:
        board: The game board to analyze.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player placing the stone.
        
    Returns:
        True if there are 5 or more contiguous stones belonging to the player
        in any direction, including the newly placed stone. False otherwise.
    """
    # Define the four directions: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more, we have a win
        if count >= 5:
            return True
            
    return False