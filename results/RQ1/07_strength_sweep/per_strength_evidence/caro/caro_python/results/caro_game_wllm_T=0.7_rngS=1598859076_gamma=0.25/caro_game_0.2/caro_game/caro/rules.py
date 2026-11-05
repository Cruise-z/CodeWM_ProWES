"""Pure rules implementation for the Caro game."""

from typing import Optional

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal
    up-right (-1,1). It counts the number of consecutive stones including the
    newly placed one.

    Args:
        board: The game board.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for dx, dy in directions:
        count = 1  # Count the placed stone itself
        
        # Check in the positive direction
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy
            
        # Check in the negative direction
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy
            
        if count >= 5:
            return True
            
    return False