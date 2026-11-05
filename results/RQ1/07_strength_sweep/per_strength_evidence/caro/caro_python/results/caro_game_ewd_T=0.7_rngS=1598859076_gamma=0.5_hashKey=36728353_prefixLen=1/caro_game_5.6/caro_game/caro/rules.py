"""Pure rules implementation for the Caro game.

This module contains the win detection logic that determines whether a
player has won by placing a stone that creates a line of five or more stones
in any of the four principal directions: horizontal, vertical, diagonal down-right,
and diagonal up-right.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    This function examines all four principal directions from the newly placed stone
    to determine if a continuous sequence of five or more stones exists.
    Directions checked:
        - Horizontal (rightward)
        - Vertical (downward)
        - Diagonal down-right
        - Diagonal up-right

    Args:
        board: The game board instance.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if a winning sequence of five or more stones exists; False otherwise.
    """
    if board.get_cell(row, col) != player:
        return False
        
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself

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