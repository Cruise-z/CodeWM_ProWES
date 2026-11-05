"""Pure rule implementations for the Caro game.

This module provides the core winning condition logic without side effects.
The primary function checks for five or more consecutively placed stones
in any of the four cardinal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutively placed stones in a
    line, including the newly placed one. Only four directional checks
    are performed (horizontal, vertical, and two diagonals).

    Args:
        board: The current board state.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if placement results in a win condition (5+ stones in a line),
        otherwise false.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions = [
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-Right
        (-1, 1),  # Up-Right
    ]

    # Check for five consecutive pieces in each direction
    for d_row, d_col in directions:
        count = 1  # Start counting with our new piece

        # Check positive direction (e.g. to the right)
        r, c = row + d_row, col + d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += d_row
            c += d_col

        # Check negative direction (e.g. to the left)  
        r, c = row - d_row, col - d_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= d_row
            c -= d_col
            
        # Win condition is met if count >= 5
        if count >= 5:
            return True
    
    return False