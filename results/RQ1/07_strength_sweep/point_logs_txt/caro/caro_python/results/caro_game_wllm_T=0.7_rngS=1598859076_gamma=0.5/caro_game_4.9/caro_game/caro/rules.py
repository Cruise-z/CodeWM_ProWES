"""
Pure rules for the Caro game implementation.

This module contains the core game logic for detecting if a move
results in a winning condition (five or more stones in a line).
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) results in a win.

    A win occurs when there are five or more stones in a line
    in any of the four principal directions:
    horizontal, vertical, diagonal down-right, diagonal up-right.

    Args:
        board: The game board to analyze.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.

    Returns:
        True if the placement results in a win (5+ stones in a line),
        False otherwise.
    """
    # Check in four principal directions: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
    
    return False