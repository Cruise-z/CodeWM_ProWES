"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board to check.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more stones in a line including the newly placed
        stone in any of the four directions, False otherwise.

    Note:
        This function assumes the stone is already placed on the board,
        and checks if it completes a winning line.
    """
    # Define the four principal directions: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, we will count how many consecutive stones belong to the player
    # including the newly placed stone itself
    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Check forward in the current direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check backward in the current direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we have 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False