"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the public API and are
used by the CaroGame engine to signal invalid operations
or game-ending states.
"""

class InvalidMoveError(Exception):
    """
    Raised when an attempted move is invalid while the game is in_progress.
    
    This includes moves that are:
    - out of the board's bounds
    - attempting to place a stone on an already occupied cell
    
    Examples:
        >>> raise InvalidMoveError("Position (15, 15) is out of bounds")
        
    Notes:
        Tests depend only on the type of the exception, not its message.
        Messages are for informative debugging only.
    """

    pass

class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.
    
    This happens when the current game status is either:
    - X_WON
    - O_WON
    - DRAW
    
    Examples:
        >>> raise GameOverError("Game already ended with X_WON status")
        
    Notes:
        Tests depend only on the type of the exception, not its message.
        Messages are for informative debugging only.
    """

    pass