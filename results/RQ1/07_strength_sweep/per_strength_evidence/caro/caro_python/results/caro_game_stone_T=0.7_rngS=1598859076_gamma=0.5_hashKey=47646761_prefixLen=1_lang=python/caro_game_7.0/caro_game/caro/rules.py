"""
Pure rule definitions for the Caro game.

This module contains the primary game rule: has_five_or_more,
which determines if a player has formed a winningline after placing a stone.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    A winning line contains five or more stones of the same player
    in a straight line (horizontally, vertically, or diagonally).

    This function evaluates all four principal directions from
    the just-placed stone and counts stones of the same player
    including the new one, returning True if any direction contains
    a continuous sequence of at least five stones.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if this move forms a continuous sequence of at least 5 stones
        in any direction, False otherwise.

    Notes:
        - Does not perform any validation on inputs.
        - Assumes that (row, col) is valid and occupied with 'player'.
        - Does not cause any mutations or side-effects.
        - Relies on the board's in_bounds and get_cell functions.
    """
    # Define four principal directional offsets (row_offset, col_offset)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    # For each direction, count consecutive stones including the new one
    for row_offset, col_offset in directions:
        # Count stones in the forward direction
        count = 1  # Start with the new stone
        current_row, current_col = row + row_offset, col + col_offset
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += row_offset
            current_col += col_offset

        # Count stones in the backward direction
        current_row, current_col = row - row_offset, col - col_offset
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= row_offset
            current_col -= col_offset

        # If we found at least 5 stones in this direction, it's a win
        if count >= 5:
            return True

    return False