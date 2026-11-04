"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions: horizontal,
    vertical, and the two diagonal directions.

    Args:
        board: The board on which to check for a win.
        row: The row index where the move is being placed.
        col: The column index where the move is being placed.
        player: The player who just made the move.

    Returns:
        True if there are five or more consecutive stones belonging to the player
        in any of the four directions; False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]

    for delta_row, delta_col in directions:
        count = 1  # Include the newly placed stone

        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False