"""Pure win detection rules for the Caro game."""

from typing import Protocol
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the placement:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object containing the game state.
        row: The row index of the move.
        col: The column index of the move.
        player: The player who just made the move.

    Returns:
        True if there are five or more consecutive stones of the same type,
        including the newly placed stone, in any of the four directions;
        False otherwise.

    Note:
        This function assumes the move has been validated to be in bounds,
        empty, and legal (not violating game constraints).
    """
    # Define the four directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]

    # For each direction, count how many consecutive stones (including current)
    # belong to the same player in that line
    for delta_row, delta_col in directions:
        count = 1  # Start counting the new stone itself

        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col

        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c)
            and board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we have 5 or more stones, return True immediately
        if count >= 5:
            return True

    # No winning line found
    return False