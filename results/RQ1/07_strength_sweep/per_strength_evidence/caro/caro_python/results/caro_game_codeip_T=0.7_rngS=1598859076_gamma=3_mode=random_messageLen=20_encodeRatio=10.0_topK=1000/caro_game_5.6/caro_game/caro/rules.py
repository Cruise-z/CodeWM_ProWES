"""Pure win detection rules for the Caro game."""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. The check is inclusive of
    the newly placed stone.

    Args:
        board: The board object representing the game state.
        row: The row index where the new stone was placed.
        col: The column index where the new stone was placed.
        player: The player who placed the new stone.

    Returns:
        True if there are five or more consecutive stones (including the new one)
        in any of the four directions; False otherwise.

    Note:
        This function assumes the move is valid (cell is occupied by player)
        and does not perform any boundary or occupancy checks.
    """
    # Direction vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to include the new stone itself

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

        # If we have 5 or more stones in a line, return True
        if count >= 5:
            return True

    return False