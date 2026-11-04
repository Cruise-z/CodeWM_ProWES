"""Pure rules for detecting wins in the Caro game."""

from typing import List, Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and diagonal up-right (-1,1).

    Args:
        board: The game board instance.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones belonging to the player
        in any of the four directions including the newly placed stone;
        False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    for dx, dy in directions:
        count = 1  # Count the newly placed stone itself

        # Check in positive direction (from (row, col))
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r + dx, c + dy

        # Check in negative direction (from (row, col))
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r, c = r - dx, c - dy

        if count >= 5:
            return True

    return False