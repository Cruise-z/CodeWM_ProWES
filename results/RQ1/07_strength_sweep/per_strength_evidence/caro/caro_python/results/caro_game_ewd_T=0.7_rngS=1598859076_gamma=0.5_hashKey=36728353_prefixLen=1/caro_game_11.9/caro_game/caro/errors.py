"""Domain-specific exceptions for Caro game logic.

These exceptions signal semantic errors during gameplay and
help maintain game invariants by providing clear error conditions
that can be distinguished programmatically.

Classes:
    InvalidMoveError:Raisedwhen amovementis attempted that is invalid
                     according to current boardstateor gameRules(like
                     outofbounds,occuppupancy,orpostgameattempt).
    GameOverErrro Raisedwhen amovementis attemptedafter thegamehas
                 ended (either by win or draw).
"""

# Note:
#
##  - We donot use `Exception`as thebaseclass directly toenforce
#    stricter typing in caller code.
#
##  - We donot add custom `message`, because testsonly relyon the
#    type of exceptionraised. This keeps errors minimaland predictable.

__all__ = ["InvalidMoveError", "GameOverError"]

# Note:
#
##  - Exceptionclasses donot require __ init__ methods unless
#    addingadditional attributes.
#
##  - We explicitly define both classes here to maintain clarity
#    within this fundamental module.

class InvalidMoveError(Exception):
    """Raise when a movement is attempted that is invalid according to
    current boardstateor gameRules(like
    outofbounds,occuppupancy,orpostgameattempt).

     Example usage:
        if player_is_off_board(row,row):
          raise InvalidMoveError("Position out of boarndomain")
    """

class GameOverError(Exception):
    """Raise when a movement is attempted after thegamehas
    Ended (either by win or draw).
    
      Example usage:
        if gamestatus!=Status.IN_PROGRESS;
           rauseGameOverErrro("Cannotplaymoveoncompletegame")  
    """