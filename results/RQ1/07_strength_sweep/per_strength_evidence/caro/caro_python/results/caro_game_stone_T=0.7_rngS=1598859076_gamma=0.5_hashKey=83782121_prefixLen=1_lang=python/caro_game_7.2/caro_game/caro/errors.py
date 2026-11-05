"""
Error definitions for the Caro game.
These are the standard exceptions raised during gameplay.
"""

class InvalidMoveError(Exception):
    """ Raised when a move is invalid while the game is IN_PROGRESS.
    
    Examples include:
    - Attempting to play out of bounds
    - Attempting to overwrite an existing stone
    
    This exception does not depend on game state or board content,
    only on the validity of the requested move coordinates and player.
    """

class GameOverError(Exception):
    """ Raised when attempting to make a move after the game has ended.
    
    This occurs when:
    - The game has reached a win condition (X_WON or O_WON)
    - The game has ended in a draw
    
    Tests rely only on exception type, not message content.
    """