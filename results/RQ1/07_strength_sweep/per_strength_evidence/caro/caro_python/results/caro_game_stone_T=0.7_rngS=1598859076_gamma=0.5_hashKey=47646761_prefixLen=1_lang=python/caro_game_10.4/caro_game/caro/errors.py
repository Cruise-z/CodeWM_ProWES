"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the publicAPI and are exported
by caro/__init__.py. They must not import from engine modules
or entrypoints like Main.py.
"""

class InvalidMoveError(Exception):
    """
    raised when a move is invalid while the game is IN_PROGRESS
    
    Examples:
        >>> try:
        ...    raise InvalidMoveError("Invalid move at (0, 0)")
        ... except InvalidMoveError:
        ...    pass
    """
    pass

class GameOverError(Exception):
    """
    raised when attempting to make a move after the game has ended (won or drawn)
    
    Examples:
        >>> try:
        ...    raise GameOverError("Game already finished")
        ... except GameOverError:
        ...    pass
    """
    pass