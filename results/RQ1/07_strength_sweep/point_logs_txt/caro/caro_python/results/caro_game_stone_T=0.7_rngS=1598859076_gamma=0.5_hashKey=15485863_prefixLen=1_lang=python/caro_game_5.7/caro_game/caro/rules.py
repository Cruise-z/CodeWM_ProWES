"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing player at (row, col) creates a line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (right)
    - Vertical (down)
    - Diagonal down-right
    - Diagonal up-right

    Args:
        board: The game board to analyze
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was just placed

    Returns:
        True if a continuous line of 5 or more stones (including the newly placed one)
        exists in any direction, False otherwise.
    """
    # Define the four directions to check: (row_delta, col_delta)
    directions: List[Tuple[int, int]] = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the forward direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Count in the reverse direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we have 5 or more connected stones, we have a win
        if count >= 5:
            return True

    return False