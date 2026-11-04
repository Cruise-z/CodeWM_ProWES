"""Pure rule implementation for detecting wins in the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) forms a continuous line of 5 or more stones.

    Checks all four principal directions:
    - Horizontal (left to right)
    - Vertical (top to bottom)
    - Diagonal descending (top-left to bottom-right)
    - Diagonal ascending (bottom-left to top-right)

    Args:
        board: The game board to analyze
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was just placed

    Returns:
        True if there are at least 5 stones (including the newly placed one) 
        in any direction forming a continuous line, False otherwise
    """
    # Define the four directions to check: horizontal, vertical, and diagonals
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (1, -1)   # diagonal down-left
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count includes the newly placed stone

        # Count in the positive direction (starting from the placed stone)
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Count in the negative direction (opposite to the placed stone)
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we have at least 5 stones in this direction, we have a win
        if count >= 5:
            return True

    return False