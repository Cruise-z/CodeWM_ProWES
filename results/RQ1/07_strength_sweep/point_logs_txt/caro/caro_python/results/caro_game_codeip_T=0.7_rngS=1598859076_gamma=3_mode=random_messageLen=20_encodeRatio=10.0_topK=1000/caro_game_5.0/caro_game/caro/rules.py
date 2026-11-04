"""Pure win detection rules for the Caro game."""

from typing import Protocol
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the placement:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object representing the game state.
        row: The row index of the move.
        col: The column index of the move.
        player: The player who just made the move.

    Returns:
        True if there are five or more consecutive stones (including the new one)
        in any of the four directions; False otherwise.

    Note:
        This function assumes that (row, col) is already confirmed to be valid
        and empty by the caller before being called, as it doesn't validate this
        itself and reads the board via in_bounds and get_cell.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Start count at 1 because the new stone counts

        # Check positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we have at least 5 stones, we've won!
        if count >= 5:
            return True

    return False