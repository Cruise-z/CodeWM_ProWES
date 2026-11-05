"""Pure rules for win detection in Caro games."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5+ stones.

    Checks all four principal directions:
        - Horizontal (0, 1)
        - Vertical (1, 0)
        - Diagonal down-right (1, 1)
        - Diagonal up-right (-1, 1)

    The check includes the newly placed stone at (row, col).
    Does not mutate board or depend on external game state.

    Args:
        board: Board object containing the current game state
        row: Target cell row
        col: Target cell col
        player: Player who placed at (row, col)

    Returns:
        True if a continuous line of 5 or more stones in any principal
        direction includes the newly placed position, False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count of consecutive player stones including (row, col)

        # Check forward direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check backward direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False