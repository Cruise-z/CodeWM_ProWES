"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the publicAPI and are exported
by caro/__init__.py. They must not import from engine modules
or entrypoints like Main.py.
"""

class InvalidMoveError(Exception):
    """
    Raised when an attempted move isinvalid while the game is in_progress.
    
    This includes moves that are:
    - Out-of-bounds
    - On an already occupied cell
    
    Message must be informative but tests rely solely on the type.
    """

    pass


class GameOverError(Exception):
    """
    Raised when an attempt is made to make amoveafterthegamehas ended.
    
    This includes moves when the status is X_WON, O_WON, or DRAW.
    
    Tests relies solelyon the type.
    """

    pass