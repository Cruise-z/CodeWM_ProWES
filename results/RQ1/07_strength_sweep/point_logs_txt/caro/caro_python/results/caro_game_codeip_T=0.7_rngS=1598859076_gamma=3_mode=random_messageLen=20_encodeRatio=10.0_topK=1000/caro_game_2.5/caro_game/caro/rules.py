"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board instance to analyze.
        row: The row index where the move is being placed.
        col: The column index where the move is being placed.
        player: The player who placed the move.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions, False otherwise.

    Note:
        This function assumes the placement at (row, col) is valid
        (i.e., the cell is empty and within bounds).
        It only counts stones that are already on the board
        and does not consider the newly placed stone.
    """
    # Direction vectors for the four principal directions:
    # (row_delta, col_delta)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]

    # For each direction, we count how many consecutive stones
    # of the same player exist going in that direction
    # from the placed stone, including the new stone itself.
    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to account for the new stone

        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we have 5 or more stones in this direction, we have a win
        if count >= 5:
            return True

    return False