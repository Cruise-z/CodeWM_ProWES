"""Pure rules for Caro game win detection.

This module contains the implementation of the win detection logic
for the Caro game. It provides a function to determine if a move
results in a winning condition by checking for five or more stones
in a row in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions (horizontal,
    vertical, and two diagonals) from the newly placed stone to see
    if there are 5 or more consecutive stones belonging to the same player.

    Args:
        board: The game board instance.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if the move results in a win (5 or more stones in a line),
        False otherwise.

    Note:
        This function assumes the move is valid and the cell at (row, col)
        contains the player's stone. The function only checks for lines
        that include the newly placed stone.
    """
    # Define the four principal directions: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1)   # Diagonal down-left
    )

    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += delta_row
            c += delta_col

        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= delta_row
            c -= delta_col

        # If we found 5 or more stones in a line, we have a winner
        if count >= 5:
            return True

    return False