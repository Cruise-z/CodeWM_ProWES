"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won by forming
a contiguous line of five or more stones in any of the four principal directions.
"""

from typing import Optional
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the newly placed
    stone to see if it connects to at least four other stones of the same player,
    forming a line of five or more stones in a row.

    The check includes the newly placed stone itself in the count. For example, if
    a player places a stone at position (2,2) and there are four adjacent stones in
    a direction (like horizontal), then this counts as a line of five.

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was just placed.

    Returns:
        True if the placed stone completes a line of five or more stones in any
        of the four directions (horizontal, vertical, diagonal down-right,
        diagonal up-right), False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone

        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found a line of 5 or more, we have a win
        if count >= 5:
            return True

    return False