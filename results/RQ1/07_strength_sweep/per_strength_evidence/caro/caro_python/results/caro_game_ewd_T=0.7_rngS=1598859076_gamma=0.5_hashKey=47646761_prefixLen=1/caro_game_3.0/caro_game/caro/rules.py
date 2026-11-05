"""Pure rules implementation for the Caro game."""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.types import Player


def has_five_or_more(
    board: 'Board', row: int, col: int, player: 'Player'
) -> bool:
    """Check if placing a stone creates five or more in a row.

    This function examines the four principal directions from the given
    position: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the number of contiguous stones including the newly placed one,
    and returns True if this count reaches five or more.

    Args:
        board: The game board to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was placed.

    Returns:
        True if there are five or more contiguous stones of the same player
        in any of the four principal directions, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1),  # Diagonal up-right
    ]

    for dr, dc in directions:
        # Count stones in the positive direction
        count = 1  # Include the new stone itself
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Count stones in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # If we found five or more stones in a row, return True
        if count >= 5:
            return True

    return False