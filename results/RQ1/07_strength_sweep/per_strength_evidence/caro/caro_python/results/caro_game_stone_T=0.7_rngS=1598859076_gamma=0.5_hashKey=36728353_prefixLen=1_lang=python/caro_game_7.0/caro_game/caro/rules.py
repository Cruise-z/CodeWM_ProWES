"""Pure rules implementation for the Caro game.

This module contains the logic for determining if a game position represents
a win condition, based on whether a newly placed stone completes a line of
five or more stones in any of the four cardinal directions.
"""

from typing import Optional, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winning line.

    A win is determined by having 5 or more stones in a row in any of the
    four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right.

    Args:
        board: The Board instance containing current stone placement
        row: The row coordinate of the newly placed stone
        col: The column coordinate of the newly placed stone
        player: The player who placed the stone at (row, col)

    Returns:
        True if the placed stone completes a sequence of 5 or more in any
        direction, False otherwise

    Precondition:
        The stone at (row, col) is assumed to belong to `player`
    """

    def count_connected_direction(
        dr: int, dc: int
    ) -> int:
        """
        Count consecutive stones in one direction including the placed stone.

        Args:
            dr: Direction change in rows (0, 1, or -1)
            dc: Direction change in columns (0, 1, or -1)

        Returns:
            Number of consecutive stones in this direction (counting placed stone)
        """
        count = 1  # Count the placed stone itself
        r, c = row, col
        
        # Count in positive direction
        while True:
            r += dr
            c += dc
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                count += 1
            else:
                break

        # Count in negative direction
        r, c = row, col
        while True:
            r -= dr
            c -= dc
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                count += 1
            else:
                break

        return count

    # Directions: (delta_row, delta_col)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for dr, dc in directions:
        if count_connected_direction(dr, dc) >= 5:
            return True

    return False