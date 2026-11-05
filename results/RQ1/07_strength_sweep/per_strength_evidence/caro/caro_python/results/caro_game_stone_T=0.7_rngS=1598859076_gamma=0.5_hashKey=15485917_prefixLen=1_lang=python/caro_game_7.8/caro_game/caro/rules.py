"""Pure win detection rules for the Caro game.

This module provides the core rule for determining if a move constitutes a win
by forming a horizontal, vertical, or diagonal sequence of five or more stones.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more consecutively positioned stones in a
    line, including the newly placed one, in one of four cardinal directions:
    horizontal, vertical, diagonal-down-right, and diagonal-up-right.

    Args:
        board: The board where the stone was placed.
        row: The row coordinate where the stone was placed.
        col: The column coordinate where the stone was placed.
        player: The player (Player.X or Player.O) who made the move.

    Returns:
        True if a win condition is met, False otherwise.
    """
    # Define the four directional vectors: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    # Check for five or more consecutively positioned stones in each direction
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly added piece

        # Check positive direction
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc

        # Check negative direction
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc

        # Win condition: at least 5 consecutive pieces
        if count >= 5:
            return True

    return False