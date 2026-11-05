"""Pure rule implementations for the Caro game.

This module implements the core winning condition logic,
checking if a particular move leads to a win by forming
a line of five or more stones in any of the four cardinal directions.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win.

    This function examines the four principal directions
    (horizontal, vertical, diagonal-down-right, diagonal-up-right)
    to count the total number of consecutive stones including the
    newly placed one. It returns True if this count equals or exceeds 5,
    indicating a win condition has been met.

    Args:
        board: The board to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player placing the stone.

    Returns:
        True if a win is formed, False otherwise.

    Note:
        The function does not mutate the board and makes
        exclusive use of board.get_cell() and board.in_bounds(),
        ensuring it operates purely on the given state.
    """

    # Define the four directional vectors: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # Right
        (1, 0),   # Down
        (1, 1),   # Down-right
        (-1, 1),  # Up-right
    ]

    for dr, dc in directions:
        count = 1  # Start counting with the newly placed stone

        # Check positive direction (away from origin point)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc

        # Check negative direction (toward origin point)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc

        # Win condition is met if count >= 5
        if count >= 5:
            return True

    return False