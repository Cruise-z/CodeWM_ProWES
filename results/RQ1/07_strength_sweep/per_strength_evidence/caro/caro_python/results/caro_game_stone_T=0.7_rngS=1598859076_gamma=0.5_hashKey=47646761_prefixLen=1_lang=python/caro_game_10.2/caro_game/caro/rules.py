"""
Win detection rule for the CaroGame.

This module contains the pure function `hasFiveOrMore` which checks if
placing a player's stone at a specific position creates five or more
contiguous stones in any of the four principal directions.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing a player at (row, col) results in a winning pattern.

    This function evaluates all four principal directional lines (horizontal,
    vertical, diagonal down-right, diagonal up-right) originating from
    the specified position to count how many contiguous stones of the same
    player exist, including the new stone.

    A win condition is met when any such directional line contains five or
    more contiguous stones of the same type.

    This is implemented as a pure function with side-effects-free operation:
      - It only uses board queries (in_bounds, getCell)
      - It does not alter game board or rules state
      - It does not import from engine or entry modules directly
    """
    directions = [
        (0, 1),   # Horizontal (→)
        (1, 0),   # Vertical (↓)
        (1, 1),   # Diagonal down right (↓→)
        (-1, 1)   # Diagonal up right (↑→)
    ]
    
    # For each direction, count consecutive same-colored stones including the new one
    for dr, dc in directions:
        # Count forward in the current direction
        counter = 1  # Start with the new stone
        # Forward direction
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                counter += 1
            else:
                break

        # Backwards direction
        for i in range(1, 5):
            r = row - dr * i
            c = col - dc * i
            if board.in_bounds(r, c) and board.get_cell(r, c) == player:
                counter += 1
            else:
                break

        # If we found at least 5 in a direction, it's a winning configuration
        if counter >= 5:
            return True

    return False