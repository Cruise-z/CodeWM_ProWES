"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of five or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board to analyze.
        row: The row coordinate where the stone is placed.
        col: The column coordinate where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are five or more consecutive stones belonging to the
        same player in any direction, False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction (starting from the placed stone)
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy
            
        # Check in the negative direction (opposite to the placed stone)
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy
            
        # If we have found five or more stones in this direction, return True
        if count >= 5:
            return True
    
    return False