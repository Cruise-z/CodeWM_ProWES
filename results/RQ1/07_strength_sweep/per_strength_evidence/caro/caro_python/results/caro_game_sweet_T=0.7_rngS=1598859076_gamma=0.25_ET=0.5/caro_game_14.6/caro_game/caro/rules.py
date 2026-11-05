"""Pure win detection rules for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines四个 principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. It counts the existing stones
    in each direction including the newly placed one to determine if a winning
    line is formed.

    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more consecutively placed stones exist 
        in any of the four specified directions, False otherwise.
    """
    # Define the four search directions: horiz, vert, diag dr, diag ur
    directions: Tuple[Tuple[int, int], ...] =((
        (0, 1),   # right
        (1, 0),   # down
        (1, 1),   # down-right
        (-1, 1)   # up-right
    ))

    max_len = 0
    
    # Check each direction
    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Search_positive and negative direction from the placed stone
        for sign in (1, -1):
            # Step through until boundary or different player
            steps = 1
            while True:
                check_row = row + sign * d_row * steps
                check_col = col + sign * d_col * steps
                
                # Break if out of bounds
                if not board.in_bounds(check_row, check_col):
                    break
                    
                # Break if encountered non-playerstone
                if board.get_cell(check_row, check_col) != player:
                    break
                    
                count += 1
                steps += 1
        
        max_len = max(max_len, count)
        if max_len >= 5:
            return True
    
    return False