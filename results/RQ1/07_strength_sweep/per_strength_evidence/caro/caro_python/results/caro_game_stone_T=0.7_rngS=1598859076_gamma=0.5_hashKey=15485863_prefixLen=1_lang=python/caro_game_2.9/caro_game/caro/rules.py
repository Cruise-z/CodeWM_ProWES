"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, and diagonal up-right) from the given position to
    determine if there's a continuous line of the specified player's stones
    including the newly placed one.

    Args:
        board: The game board instance.
        row: The row coordinate where the move was made.
        col: The column coordinate where the move was made.
        player: The player whose move we are evaluating for a win.

    Returns:
        True if there are 5 or more consecutive stones belonging to player
        in any of the four directions, False otherwise.

    Note:
        This is a pure function with no side effects. It reads the board
        but does not modify it. It relies solely on board.in_bounds and
        board.get_cell methods.
    """
    # Define the four directions: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    for delta_row, delta_col in directions:
        count = 1  # Count the new stone itself
        
        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
        
        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we have 5 or more stones in a row, we have a win
        if count >= 5:
            return True
    
    return False