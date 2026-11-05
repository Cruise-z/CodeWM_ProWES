"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to count the total connected
    stones including the placed one. It returns True if any direction has 5 or
    more stones in a line.

    Args:
        board: The board instance to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones (inclusive of the placed one) exists
        in any of the four principal directions, False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Right (horizontal)
        (1, 0),   # Down (vertical)
        (1, 1),   # Down-right diagonal
        (-1, 1)   # Up-right diagonal
    )

    # Check each direction
    for d_row, d_col in directions:
        count = 1  # Start with 1 to include the placed stone
        
        # Check in the positive direction
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col
            
        # Check in the negative direction
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= d_row
            c -= d_col
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
    
    return False