"""Pure rules for the Caro game."""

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

    The count includes the newly placed stone at (row, col).

    Args:
        board: The game board to analyze.
        row: The row position where the player is to be placed.
        col: The column position where the player is to be placed.
        player: The player whose stone is being placed.

    Returns:
        True if placing player at (row, col) creates a line of 5 or more stones,
        False otherwise.
    """
    # Four directional offsets: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself

        # Check in negative direction (backwards from the placed stone)
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc

        # Check in positive direction (forwards from the placed stone)
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc

        # If we found 5 or more in a line, return True
        if count >= 5:
            return True

    return False