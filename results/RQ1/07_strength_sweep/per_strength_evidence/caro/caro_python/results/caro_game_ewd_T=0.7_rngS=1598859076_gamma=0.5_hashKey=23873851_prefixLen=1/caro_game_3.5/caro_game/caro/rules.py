"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The primary function checks for five or more
consecutive stones in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the newly placed
    stone to see if it connects to at least 4 other stones of the same player,
    forming a line of 5 or more stones (a win).

    The directions checked are:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right (SE direction)
    - Diagonal up-right (NE direction)

    Args:
        board: The game board being checked.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if the placement creates a line of 5 or more stones, False otherwise.
    """
    # Check all four directions: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself

        # Check in positive direction (e.g., right for horizontal)
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in negative direction (e.g., left for horizontal)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True

    return False