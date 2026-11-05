"""Pure rule implementation for detecting winning conditions in Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if there's a continuous
    line of the same player's stones that is at least 5 long, inclusive of the
    newly placed stone.

    Args:
        board: The game board instance.
        row: The row coordinate where the new stone is placed.
        col: The column coordinate where the new stone is placed.
        player: The player whose stone was just placed.

    Returns:
        True if a line of 5 or more stones (including the new one) exists in any
        of the four directions, False otherwise.
    """
    # Define the four directions: horizontal, vertical, and two diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    )

    # For each direction, count consecutive stones including the new one
    for dx, dy in directions:
        count = 1  # Start with 1 to include the newly placed stone

        # Count in the positive direction
        x, y = row + dx, col + dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x += dx
            y += dy

        # Count in the negative direction
        x, y = row - dx, col - dy
        while board.in_bounds(x, y) and board.get_cell(x, y) == player:
            count += 1
            x -= dx
            y -= dy

        # If we found 5 or more stones in a row, return True
        if count >= 5:
            return True

    return False