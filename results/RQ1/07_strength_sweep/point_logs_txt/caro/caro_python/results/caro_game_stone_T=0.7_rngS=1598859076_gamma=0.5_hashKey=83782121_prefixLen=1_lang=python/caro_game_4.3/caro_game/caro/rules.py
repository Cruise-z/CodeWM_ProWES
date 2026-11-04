"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0, 1), vertical (1, 0), diagonal down-right (1, 1),
    and diagonal up-right (-1, 1).

    Args:
        board: The game board to check.
        row: The row coordinate of the move.
        col: The column coordinate of the move.
        player: The player who made the move.

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

        # Check in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Check in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True

    return False