"""Pure rules implementation for Caro game winning conditions.

Provides a single, pure function for detecting five or more stones
in a line in any of the four cardinal directions.
"""

from typing import List, Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win occurs when there are five or more stones in a horizontal,
    vertical, or diagonal line. This function checks all four
    directions from the placed stone.

    Args:
        board: Board on which the play occurs.
        row: Vertical coordinate (0-based index) for the played position.
        col: Horizontal coordinate (0-based index) for the played position.
        player: Player whose stones we are checking for a winning sequence.

    Returns:
        True if a sequence of five or more stones exists in ANY
        direction (horizontally, vertically, or diagonally), False otherwise.
    """

    if not board.in_bounds(row, col):
        # Not possible, since caller ensures placement is valid
        raise IndexError("Position not in bounds for board")
    if board.get_cell(row, col) is not None:
        # Not possible, since caller ensures cell is empty
        raise ValueError("Position not actually vacant")

    directions: List[Tuple[int, int]] = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal right-down
        (-1, 1), # Diagonal right-up
    ]

    for delta_row, delta_col in directions:
        counter = 0
        r, c = row, col
        
        # Count forward in this direction
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            counter += 1
            r += delta_row
            c += delta_col
            
        r, c = row - delta_row, col - delta_col  # Step backwards one
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            counter += 1
            r -= delta_row
            c -= delta_col
            
        if counter >= 5:
            return True

    return False