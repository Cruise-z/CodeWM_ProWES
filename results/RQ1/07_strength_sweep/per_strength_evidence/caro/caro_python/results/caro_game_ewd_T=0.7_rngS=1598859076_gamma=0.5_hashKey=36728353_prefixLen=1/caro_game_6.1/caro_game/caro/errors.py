"""Exception types for Caro game errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.
    
    This occurs when:
    - The move is outside the board boundaries.
    - The target cell is already occupied.
    """

    pass


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.
    
    This occurs when:
    - The game has already been won by a player.
    - The game has ended in a draw.
    """

    pass