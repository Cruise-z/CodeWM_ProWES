"""Pure rules implementation for the Caro game."""

from typing import List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) to determine if the newly placed
    stone contributes to a winning line (5 or more stones connected).

    Args:
        board: The Board instance representing the current game state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a line of 5 or more stones exists through (row, col), False otherwise.
    """
    # Define the four directional vectors: (row_step, col_step)
    directions: List[tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself

        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r + delta_row, c + delta_col

        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r, c = r - delta_row, c - delta_col

        if count >= 5:
            return True

    return False