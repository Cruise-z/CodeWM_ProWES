"""Pure rules for win detection in the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    The check includes the newly placed stone at (row, col).

    Args:
        board: The game board to analyze.
        row: The row-coordinate where the stone is being placed.
        col: The column-coordinate where the stone is being placed.
        player: The player whose stone is being placed.

    Returns:
        True if a line of 5 or more stones in any direction exists,
        False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself

        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False