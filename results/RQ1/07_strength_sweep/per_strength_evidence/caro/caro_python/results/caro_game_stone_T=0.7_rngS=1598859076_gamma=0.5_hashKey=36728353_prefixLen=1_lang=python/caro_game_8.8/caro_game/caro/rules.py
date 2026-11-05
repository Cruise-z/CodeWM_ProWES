"""Pure rules for Caro game logic, focusing on win detection."""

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
) -> bool:
    """Check if a sequence of same-player cells exists along a direction.

    Args:
        board: The Board instance.
        start_row: Starting row coordinate.
        start_col: Starting column coordinate.
        delta_row: Directional change in rows (0, 1, or -1).
        delta_col: Directional change in columns (0, 1, or -1).
        player: Player whose stones we're counting.

    Returns:
        True if a sequence of 5 or more stones exists in this direction, False otherwise.
    """
    count = 0
    current_row, current_col = start_row, start_col
    
    while (
        board.in_bounds(current_row, current_col) and
        board.get_cell(current_row, current_col) == player
    ):
        count += 1
        current_row += delta_row
        current_col += delta_col
    
    return count >= 5


def _check_directions(
    board: Board,
    row: int,
    col: int,
    player: Player
) -> bool:
    """Check all four primary diagonal/axis directions from a given cell.

    Args:
        board: The Board instance.
        row: Cell's row coordinate.
        col: Cell's column coordinate.
        player: Player whose stones we're checking.

    Returns:
        True if a sequence of 5 or more stones exists in one of the directions, False otherwise.
    """
    directions: List[Tuple[int, int]] = [
        (0, 1),  # Horizontal right
        (1, 0),  # Vertical down
        (1, 1),  # Diagonal down-right
        (-1, 1), # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        if _check_direction(board, row, col, delta_row, delta_col, player):
            return True
    return False


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Determine if playing a stone at (row, col) creates a winning sequence.

    This function checks all four primary axes (horizontal, vertical, and two diagonals)
    for a sequence of five or more stones belonging to the specified player, starting
    from the newly placed stone.

    Args:
        board: An initialized Board with at least size * size cells.
        row: Coordinate where stone is to be played (0-based index within [0, size)).
        col: Coordinate where stone is to be played (0-based index within [0, size)).
        player: Player making the play.

    Returns:
        True if the resulting configuration includes 5 or more stones in succession
        in one of the principal directions; False otherwise.
    """
    return _check_directions(board, row, col, player)