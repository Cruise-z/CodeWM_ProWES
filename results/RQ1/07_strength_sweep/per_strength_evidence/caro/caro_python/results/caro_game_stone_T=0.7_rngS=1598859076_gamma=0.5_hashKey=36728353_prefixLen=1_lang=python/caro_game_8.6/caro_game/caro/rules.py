"""Pure rules implementation for Caro game logic.

This module contains pure functions that define the win conditions
and game logic withoutside effects or state dependencies.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def _count_consecutive(board: Board, row: int, col: int, dx: int, dy: int, player: Player) -> int:
    """Count consecutive stones of the same color in one direction.

    Args:
        board: The game board to analyze.
        row: Starting row coordinate.
        col: Starting column coordinate.
        dx: Direction change in rows (0, 1, or -1).
        dy: Direction change in columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        Number of consecutive stones (including the starting point) in this direction.
    """
    count = 0
    r, c = row, col
    while board.in_bounds(r, c) and board.get_cell(r, c) == player:
        count += 1
        r += dx
        c += dy
    return count


def _check_directions(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if the player wins in any of the principal directions.

    Args:
        board: Board state.
        row: Coordinate where new stone is being added.
        col: Coordinate where new stone is being added.
        player: Player making the current move.

    Returns:
        True if the player wins (has at least 5 stones in a row), False otherwise.
    """
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal right-down
        (-1, 1),  # Diagonal right-up
    ]
    
    for dx, dy in directions:
        forwards = _count_consecutive(board, row, col, dx, dy, player)
        backwards = _count_consecutive(board, row, col, -dx, -dy, player)
        if forwards + backwards - 1 >= 5:
            return True
    return False


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if adding the player's stone at (row, col) creates a winning line.

    This function checks all four primary directions (horizontally, vertically,
    and two diagonally) to determine if the player wins immediately upon placing
    their piece at the specified coordinates.

    Args:
        board: Current state of the board.
        row: Coordinate where new stone is being added.
        col: Coordinate where new stone is being added.
        player: Player making the current move.

    Returns:
        True if the player wins, False otherwise.
    """
    return _check_directions(board, row, col, player)