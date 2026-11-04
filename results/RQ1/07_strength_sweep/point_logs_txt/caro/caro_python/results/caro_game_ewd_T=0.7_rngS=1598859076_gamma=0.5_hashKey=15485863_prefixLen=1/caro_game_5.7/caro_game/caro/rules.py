"""Pure rule implementation for detecting wins in the Caro game."""

from typing import List
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a player token at (row, col) forms a line of five or more stones.

    Checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)

    The function counts including the newly placed stone.

    Args:
        board: The game board to analyze
        row: The row coordinate where the new stone is placed
        col: The column coordinate where the new stone is placed
        player: The player whose stone was placed

    Returns:
        True if there are at least five stones (including the new one) 
        in any direction forming a continuous line, False otherwise
    """
    # Define the four directions to check: horizontal, vertical, and two diagonals
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1)   # diagonal up-right
    ]

    for dr, dc in directions:
        count = 1  # Count the newly placed stone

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

        # If we have at least 5 stones in this direction, we have a win
        if count >= 5:
            return True

    return False