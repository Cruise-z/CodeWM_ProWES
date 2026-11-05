"""
Pure game rule implementations for the Caro (Gomoku) game.

This module contains functions that implement core gameplay logic
such as detecting winning conditions, without side-effects or
direct dependencies on the CaroGame engine.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing a stone at (row, col) forms a winning sequence.

    A winning sequence is defined as a continuous line of at least five
    consecutive stones of the same type, including the newly placed one.

    This check considers four principal directional lines:
      - Horizontal (left-to-right)
      - Vertical (top-to-bottom)
      - Diagonal down-right ( ↘ )
      - Diagonal up-right ( ↖ )

    A stone counts towards a winning sequence in a direction if:
      - It is placed adjacent (in the same line)
      - It is the same type as the player
      - It extends an already-existing line in the same or opposite directions

    This method does not alter game board or status. It is purely
    a functional rule check based upon current game board and move.

    This check is safe even if row/col is not currently empty, since it
    examines the board for existing connections in four key axes.

    Arguments:
        board: The game board to evaluate
        row: The zero-based row index of the new stone
        col: The zero-based column index of the new stone
        player: The player whose stone is being placed

    Returns:
        True if this placement creates or continues at least five stones
        in a straight sequence in one of the four principal axes,
        False if not.

    Examples:
        >>> from caro.types import Player
        >>> from caro.board import Board
        >>> b = Board(15)
        >>> b.set_cell(0, 0, Player.X)
        >>> b.set_cell(0, 1, Player.X)
        >>> b.set_cell(0, 2, Player.X)
        >>> b.set_cell(0, 3, Player.X)
        >>> b.set_cell(0, 4, Player.X)
        >>> b.is_empty(0, 5)  # True
        >>> result = has_five_or_more(b, 0, 5, Player.X)
        >>> result
        True
    """
    if not board.in_bounds(row, col):
        raise AssertionError(
            f"Attempted to check for five-or-more at {row}, {col} "
            f"on a {board.size}x{board.size} board."
        )

    directions = [
        (0,  1),   # Horizontal right
        (1,  0),   # Vertical down
        (1,  1),   # Diagonal down-right
        (-1, 1),   # Diagonal up-right
    ]

    # Count stones in the current direction and in the opposing one
    for dr, dc in directions:
        # Count stones in this direction including the new one
        # We iterate from -4 up to +4 (inclusive) around our new stone
        # This accounts for sequences that might span multiple positions
        # and allow us to count all possible lines
        total_count = 1  # Start with the new stone (placed here)

        # Count forwards (in the step) from (row, col)
        for i in range(1, 5):
            r = row + dr * i
            c = col + dc * i
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                total_count += 1
            else:
                break

        # Count backwards (opposite the step) from (row, col)
        for i in range(1, 5):
            r = row - dr * i
            c = col - dc * i
            if not board.in_bounds(r, c):
                break
            if board.get_cell(r, c) == player:
                total_count += 1
            else:
                break

        # If we found at least 5 stones in a straight sequence, return True
        if total_count >= 5:
            return True

    # If no direction contained 5 or more stones, return False
    return False