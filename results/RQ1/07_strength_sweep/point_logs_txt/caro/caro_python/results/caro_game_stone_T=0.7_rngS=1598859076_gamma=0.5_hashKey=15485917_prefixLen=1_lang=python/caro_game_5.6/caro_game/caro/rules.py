"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions from the newly placed
    stone: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the total number of consecutive stones including the newly placed
    one, and returns True if this count is at least 5.

    Args:
        board: The board instance on which the check is performed.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player (X or O) whose move is being evaluated.

    Returns:
        True if a line of 5 or more stones exists in any of the four directions,
        False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # Check each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to count the newly placed stone

        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more stones in a line, we've found a win
        if count >= 5:
            return True

    return False