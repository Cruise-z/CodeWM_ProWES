"""Pure rule implementations for the Caro game.

This module provides the core win detection logic implemented as pure functions
that do not modify game state. These functions can be tested independently
and are used by the game engine for win condition checks.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detects if placing player at (row, col) creates a line of five or more stones.

    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. Counts include the newly placed stone at (row, col),
    and returns True if any direction has five or more consecutive stones.

    Args:
        board: The board to examine for win condition.
        row: The row index where the stone was placed (newly added).
        col: The column index where the stone was placed (newly added).
        player: The player (Player.X or Player.O) that placed the stone.

    Returns:
        bool: True if a win condition (5+ stones in a straight line) exists
              with player at this spot; otherwise false.
    """
    if not board.in_bounds(row, col) or board.get_cell(row, col) != player:
        return False

    # Define the four directional vectors: horizontal, vertical, diagonal-down, diagonal-up
    directions = [
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-Right
        (-1, 1),  # Up-Right
    ]

    for dr, dc in directions:
        count = 1  # Start counting the placed stone
        
        # Check positive direction (from (row, col) forward)
        r, c = row + dr, col + dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r += dr
            c += dc

        # Check negative direction (from (row, col) backwards)
        r, c = row - dr, col - dc
        while (board.in_bounds(r, c) and
               board.get_cell(r, c) == player):
            count += 1
            r -= dr
            c -= dc

        if count >= 5:
            return True
    
    return False