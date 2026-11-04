"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions: horizontal,
    vertical, and the two diagonal directions.

    Args:
        board: The board on which to check for a win.
        row: The row index where the move is played.
        col: The column index where the move is played.
        player: The player who just made the move.

    Returns:
        True if the move creates a line of at least 5 stones, False otherwise.
    """
    # Direction vectors for checking lines:
    # (row_delta, col_delta)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because we're checking the last move
        
        # Check forward
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we have 5 or more stones in this direction
        if count >= 5:
            return True
            
    return False