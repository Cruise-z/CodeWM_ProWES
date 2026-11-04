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
        It only counts stones that are already present on the board
        along each direction, including the newly placed stone.
    """
    # Direction vectors for the four principal axes
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, count how many consecutive stones (including the new one)
    # exist starting from the placed position in that direction
    for delta_row, delta_col in directions:
        count = 1  # Start counting with the new stone itself

        # Check forward in this direction
        for i in range(1, 5):  # Check up to 4 more stones
            check_row = row + delta_row * i
            check_col = col + delta_col * i
            if (
                board.in_bounds(check_row, check_col) and
                board.get_cell(check_row, check_col) == player
            ):
                count += 1
            else:
                break

        # Check backward in this direction
        for i in range(1, 5):  # Check up to 4 more stones
            check_row = row - delta_row * i
            check_col = col - delta_col * i
            if (
                board.in_bounds(check_row, check_col) and
                board.get_cell(check_row, check_col) == player
            ):
                count += 1
            else:
                break

        # If we have 5 or more stones in a line, return True immediately
        if count >= 5:
            return True

    # No winning line found
    return False