"""Pure rules implementation for the Caro game."""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function checks all four principal directions:
    horizontal (0, 1), vertical (1, 0), diagonal down-right (1, 1),
    and diagonal up-right (-1, 1).

    Args:
        board: The game board to check.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player whose stone is being placed.

    Returns:
        True if there are 5 or more contiguous stones of the same player
        in any of the four directions, including the newly placed stone;
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dy, dx in directions:
        count = 1  # Count the new stone itself
        
        # Count stones in the positive direction
        y, x = row + dy, col + dx
        while board.in_bounds(y, x) and board.get_cell(y, x) == player:
            count += 1
            y, x = y + dy, x + dx
            
        # Count stones in the negative direction
        y, x = row - dy, col - dx
        while board.in_bounds(y, x) and board.get_cell(y, x) == player:
            count += 1
            y, x = y - dy, x - dx
            
        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True
            
    return False