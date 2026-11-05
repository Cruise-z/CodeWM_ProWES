"""Pure rules for determining game outcomes in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal,
    vertical, and two diagonals, counting the number of consecutive
    stones including the newly placed one.

    Args:
        board: The board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who just placed the stone.

    Returns:
        True if a line of five or more stones exists through (row, col),
        False otherwise.

    Note:
        The function assumes that the cell at (row, col) already contains
        the stone of the specified player. It counts this stone in the total.
    """
    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    )

    # Check each direction for a sequence of five or more stones
    for dr, dc in directions:
        count = 1  # Start count at 1 to include the newly placed stone

        # Check positive direction (from the placed stone outward)
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc

        # Check negative direction (from the placed stone outward)
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc

        # If we have 5 or more stones in this direction, the player has won
        if count >= 5:
            return True

    return False