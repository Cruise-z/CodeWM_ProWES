"""Pure rule implementations for the Caro game.

This module implements the core winning condition check:
has_five_or_more(), which determines if a stone placement creates
a line of five or more stones in any of the four cardinal directions.
"""

from typing import List, Optional
from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) produces five or more aligned stones.

    This checks all four cardinal directions: horizontal, vertical, and two diagonals.
    The check includes the newly placed stone at (row, col) in the count.

    Args:
        board: The board to examine.
        row: The row coordinate of the newly placed stone.
        col: The column coordinate of the newly placed stone.
        player: The player placing the stone.

    Returns:
        True if a win condition is met (5+ stones in a row), False otherwise.
    """
    if not board.in_bounds(row, col):
        return False

    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Lower right
        (-1, 1)   # Upper right
    ]

    for dr, dc in directions:
        count = 1  # Start with the newly placed stone

        # Check in positive direction
        r, c = row + dr, col + dc
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += dr
            c += dc

        # Check in negative direction
        r, c = row - dr, col - dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True
    
    return False