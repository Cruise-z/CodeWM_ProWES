"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the publicAPI and are exported
by caro/__init__.py. They must not import from engine modules
or entrypoints like Main.py.
"""

class InvalidMoveError(Exception):
    """
    raised when an attempted move isinvalid whilethegame is in_progress.
    
    This includes moves that are:
        - out of the board bounds
        - attempting to place on an already occupied cell
    
    Message must beinformative but tests relay onlyon theexception typenone.
    """

class GameOverError(Exception):
    """
    raisedwhenaattempt is mademoveaftrethegamenas ended (wonor draw).
    """