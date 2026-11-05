"""
Pure rule implementation for the Caro game.

This module contains the rule logic for determining if a player has
won by placing their fifth consecutive piece in any of the four
principal directions (horizontal, vertical, diagonal down-right,
diagonal up-right).
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This function checks all four principal directions from the given position:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). For each direction, it counts consecutive
    pieces including the newly placed one, returning True if five or more
    pieces form a connected line.

    Args:
        board: The game board to analyze.
        row: The row coordinate of the recently placed piece.
        col: The column coordinate of the recently placed piece.
        player: The player who made the most recent move.

    Returns:
        True if the most recent move resulted in five or more consecutive
        pieces in any direction, False otherwise.
    """
    # Direction vectors: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        # Count in both directions from the placed piece
        count = 1  # Include the piece just placed

        # Check in the forward direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Check in the backward direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we have five or more consecutive pieces, return True
        if count >= 5:
            return True

    return False