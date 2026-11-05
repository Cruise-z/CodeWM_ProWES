"""Pure win detection rules for the Caro game.

This module implements the core rule for determining if a move
results in a win by placing five or more stones in a row
in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win.

    A win is defined as five or more consecutively placed stones
    in a straight line (horizontal, vertical, or diagonal).

    Args:
        board: The board to examine.
        row: The row index where the stone is to be placed.
        col: The column index where the stone is to be placed.
        player: The player placing the stone.

    Returns:
        True if this move constitutes a win (5+ in a row), False otherwise.

    Note:
        The check includes the newly placed stone at (row, col)
        and examines in four cardinal directions:
        - horizontal (left and right)
        - vertical (up and down)
        - diagonal down-right (South-East)
        - diagonal up-right (North-East)
    """
    if not board.in_bounds(row, col):
        return False

    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # Right (horizontal)
        (1, 0),   # Down (vertical)
        (1, 1),   # South-East (diagonal)
        (-1, 1)   # North-East (diagonal)
    ]

    for dr, dc in directions:
        count = 1  # Start counting the placed stone
        
        # Check in positive direction (e.g. to the right for horizontal)
        r, c = row + dr, col + dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction (e.g. to the left for horizontal)
        r, c = row - dr, col - dc
        while (
            board.in_bounds(r, c) and
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= dr
            c -= dc
            
        # Win condition: 5 or more stones in a row
        if count >= 5:
            return True
    
    return False