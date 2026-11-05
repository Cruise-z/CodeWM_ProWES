"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a move creates a winning
condition in the Caro game. The rule functions are pure and depend only
on the board state and the last move played.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the board in four primary directions:
    - Horizontal (0, 1)
    - Vertical (1, 0)
    - Diagonal Down-Right (1, 1)
    - Diagonal Up-Right (-1, 1)

    Args:
        board: The Board instance containing current state.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a continuous line of five or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directional vectors we're checking
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    # We need to check in both directions along each axis
    # So we count the stones in both directions and add them together
    for delta_row, delta_col in directions:
        count = 1  # Start counting with the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True

    return False