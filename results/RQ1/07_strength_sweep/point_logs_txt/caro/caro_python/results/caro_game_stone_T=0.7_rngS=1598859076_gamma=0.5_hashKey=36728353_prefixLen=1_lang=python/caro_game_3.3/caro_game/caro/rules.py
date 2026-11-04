"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to determine if the newly placed
    stone contributes to a winning line of five or more stones.

    Args:
        board: The game board instance.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists in any of the four directions,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dx, dy in directions:
        count = 1  # Count the newly placed stone itself

        # Count in positive direction (e.g., right if dx=0, dy=1)
        r, c = row + dx, col + dy
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r += dx
            c += dy

        # Count in negative direction (e.g., left if dx=0, dy=1)
        r, c = row - dx, col - dy
        while (
            board.in_bounds(r, c) and board.get_cell(r, c) == player
        ):
            count += 1
            r -= dx
            c -= dy

        if count >= 5:
            return True

    return False