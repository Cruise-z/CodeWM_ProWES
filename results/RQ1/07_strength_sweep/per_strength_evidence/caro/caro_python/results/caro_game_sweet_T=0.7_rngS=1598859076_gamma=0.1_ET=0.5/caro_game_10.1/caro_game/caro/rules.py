"""Pure rule implementations for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    A line is formed by coins that are connected horizontally, vertically,
    or diagonally. Count includes the newly placed stone.

    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if placing the stone causes that player to have 5 or more tokens
        in a line (horizontal, vertical, or diagonal), False otherwise.
    """
    # Four directions: Right, Down, Down-Right, Down-Left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))

    for row_dir, col_dir in directions:
        count = 1  # Count the freshly placed stone itself

        # Forward direction
        r, c = row + row_dir, col + col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += row_dir
            c += col_dir

        # Backward direction
        r, c = row - row_dir, col - col_dir
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= row_dir
            c -= col_dir

        if count >= 5:
            return True

    return False