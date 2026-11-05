"""
Pure rule definitions for the Caro game.

This module contains the primary game rule: has_five_or_more,
which determines if a player has formed a winningline after placing a stone.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: "Board", row: int, col: int, player: "Player"
) -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning line.

    A win occurs when there are five or more contiguous stones of the same
    player in a straight line (horizontally, vertically, or diagonally).

    This function evaluates all four principal directions from (row, col):
    - Horizontal (left-to-right)
    - Vertical (top-to-bottom)
    - Diagonal down-right (bottom-left to top-right)
    - Diagonal up-right (top-left to bottom-right)

    This is a pure function with no side-effects. It only reads from
    the board and does not modify game state.

    Args:
        board: The game board to evaluate.
        row: The zero-based row index of the new stone.
        col: The zero-based column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if five or more contiguous stones of the same player
        exist in at least one of the four principal lines, False otherwise.

    Note:
        This assumes the new stone is placed and verified valid,
        i.e. it's on the board and unoccupied.
        All directions count inclusively including the new stone.
        This means counting begins from (row, col).
    """
    if not board.in_bounds(row, col):
        # This shouldn't happen if called properly by the engine
        # since engine should have checked in_bounds before.
        return False

    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal down-right (↗)
        (-1, 1),  # Diagonal up-right (↖)
    ]

    for dr, dc in directions:
        # Count stones in the current direction
        # Starting with the new stone
        count = 1

        # Count forward in the current direction
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                count += 1
            else:
                break

        # Count backwards in the current direction
        for i in range(1, 5):
            r = row - dr * i
            c = col - dc * i
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                count += 1
            else:
                break

        # If we found 5 or more stones in a straight line, return True
        if count >= 5:
            return True

    return False