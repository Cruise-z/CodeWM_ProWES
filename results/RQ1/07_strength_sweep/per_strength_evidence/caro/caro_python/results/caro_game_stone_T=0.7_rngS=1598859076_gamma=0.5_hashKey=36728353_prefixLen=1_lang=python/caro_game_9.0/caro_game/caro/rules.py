"""Pure rules implementation for Caro game winning conditions.

This module contains the logic for determining if a given move creates
five or more stones in a row in any of the four cardinal directions.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def _check_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
    player: Player
) -> int:
    """Count consecutive stones in one direction from a starting point.

    Args:
        board: Board instance containing game state.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1).
        delta_col: Directional change in columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        Number of consecutive stones (including the starting stone) in this direction.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while True:
        # Stop if we're outside the board
        if not board.in_bounds(current_row, current_col):
            break
        # Stop if the current cell doesn't contain the player's stone
        if board.get_cell(current_row, current_col) != player:
            break
            
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count


def _count_total(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> int:
    """Count total consecutive stones (in both directions) through a point.

    Args:
        board: Board instance containing game state.
        row: Coordinate where we want to check.
        col: Coordinate where we want to check.
        player: Player whose stones we're counting.

    Returns:
        Maximum number of consecutive stones including the placed stone in both directions.
    """
    counts = []

    directions = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (-1, 1)  # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        forward_count = _check_direction(board, row, col, delta_row, delta_col, player)
        reverse_row = row - delta_row
        reverse_col = col - delta_col
        reverse_count = _check_direction(board, reverse_row, reverse_col, -delta_row, -delta_col, player)
        counts.append(forward_count + reverse_count - 1)  # Subtract 1 because middle is counted twice
    return max(counts)


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if a newly placed stone results in five or more stones in a row.

    This function examines all four cardinal directions from the newly placed
    stone and determines if the total number equals or exceeds five.

    Args:
        board: Board with current state.
        row: Row of the newly placed stone.
        col: Column of the newly placed stone.
        player: Player whose stones we are checking for a winning sequence.

    Returns:
        True if the placement results in exactly four or more stones in one of the
        horizontal, vertical, or diagonal lines, False otherwise.
    """
    # Validate inputs
    if not board.in_bounds(row, col):
        raise ValueError(
            f'Coordinates [{row}, {col}] out of bounds for board of size {board.size}')

    if board.get_cell(row, col) is not None:
        raise ValueError(
            f'Cannot place player {player} at [{row}, {col}] because it is already occupied.'
            )

    
    # We need to check if the placed stone contributes enough to form
    # five or more stones in some combination
    return _count_total(board, row, col, player) >= 5