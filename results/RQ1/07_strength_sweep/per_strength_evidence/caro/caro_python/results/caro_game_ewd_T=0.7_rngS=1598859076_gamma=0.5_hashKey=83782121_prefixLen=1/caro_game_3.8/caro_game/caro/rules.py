"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions: horizontal, vertical,
    diagonal down-right, and diagonal up-right. The count includes the newly
    placed stone at (row, col).

    Args:
        board: The game board to analyze.
        row: The row coordinate of the recently placed stone.
        col: The column coordinate of the recently placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more consecutive stones belonging to the player
        in any of the four directions; False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for delta_row, delta_col in directions:
        # Count stones in the positive direction
        count = 1  # Include the newly placed stone
        current_row, current_col = row + delta_row, col + delta_col
        
        # Continue moving in the positive direction while stones belong to the same player
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col

        # Count stones in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        
        # Continue moving in the negative direction while stones belong to the same player
        while (
            board.in_bounds(current_row, current_col)
            and board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col

        # If we found a line of 5 or more stones, return True immediately
        if count >= 5:
            return True

    # If no winning line was found in any direction
    return False