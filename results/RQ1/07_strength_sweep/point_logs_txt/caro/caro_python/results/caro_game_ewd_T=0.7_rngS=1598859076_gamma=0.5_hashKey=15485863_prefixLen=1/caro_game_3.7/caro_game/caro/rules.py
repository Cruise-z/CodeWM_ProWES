"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) creates a line of five or more stones.

    Checks all four principal directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal down-right (1, 1)
    - Diagonal up-right (-1, 1)

    Args:
        board: The game board to analyze.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone is being placed.

    Returns:
        True if a continuous line of five or more stones (including the new one) exists
        in any of the four directions, False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for dx, dy in directions:
        count = 1  # Count the newly placed stone

        # Count in the positive direction (dx, dy)
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy

        # Count in the negative direction (-dx, -dy)
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy

        # If we have 5 or more in a row, we have a win
        if count >= 5:
            return True

    return False