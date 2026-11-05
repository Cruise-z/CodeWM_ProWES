"""
Pure rules implementation for the Caro game.

This module contains the rule functions that implement the core gameplay logic,
such as detecting whether a player has formed a winning sequence of five or more stones.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .types import Player


def has_five_or_more(board: "Board", row: int, col: int, player: "Player") -> bool:
    """
    Determine if placing a stone at (row, col) results in a winning sequence.

    A win occurs when there are five or more stones of the same player
    in a continuous line in any of the four principal directions:
    horizontal, vertical, diagonal down-right, and diagonal up-right.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the new stone.

    Returns:
        True if the new stone creates a winning sequence (five or more in a line),
        False otherwise.
    """
    if not board.in_bounds(row, col):
        raise IndexError(f"Cell ({row}, {col}) is out of bounds")

    if board.get_cell(row, col) is not None:
        raise ValueError(f"Cell ({row}, {col}) is already occupied")

    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        count = 1  # Count the new stone itself

        # Count in the positive direction (dr, dc)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count in the negative direction (-dr, -dc)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found five or more stones in a line, player has won
        if count >= 5:
            return True

    return False