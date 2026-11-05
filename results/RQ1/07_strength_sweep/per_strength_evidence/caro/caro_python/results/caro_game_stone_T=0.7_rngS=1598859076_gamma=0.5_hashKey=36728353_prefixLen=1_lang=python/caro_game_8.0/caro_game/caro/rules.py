"""Pure rules implementation for the Caro game.

This module contains pure functional logic for determining game-winning
conditions based on board state and recent move.
"""

from typing import Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning sequence.

    This function examines all four primary cardinal directions from the
    specified coordinate to determine if a sequence of five or more stones
    (including the newly placed stone) is present.

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who placed the most recent stone.

    Returns:
        True if a sequence of five or more stones exists in any of the four
        primary directions, False otherwise.

    This function only accesses board via in_bound and get_cell methods,
    so it does not require mutation or direct grid access.
    """

    # Define the four directional vectors: (delta_row, delta_col)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True

    return False