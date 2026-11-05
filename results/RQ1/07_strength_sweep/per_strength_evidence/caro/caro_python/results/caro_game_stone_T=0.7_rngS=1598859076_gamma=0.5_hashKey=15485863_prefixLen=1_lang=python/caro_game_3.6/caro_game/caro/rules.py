"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    The count includes the newly placed stone.

    Args:
        board: The game board instance.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more contiguous stones (including the new one)
        in any of the four directions, False otherwise.
    """
    # Define the four direction vectors: horizontal, vertical, diag down-right, diag up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col

        # Count in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col

        if count >= 5:
            return True

    return False