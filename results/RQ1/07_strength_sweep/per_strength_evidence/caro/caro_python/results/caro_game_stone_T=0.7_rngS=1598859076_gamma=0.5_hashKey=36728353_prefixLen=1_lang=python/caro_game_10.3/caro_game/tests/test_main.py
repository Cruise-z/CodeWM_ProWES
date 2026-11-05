""" Automated tests for the Caro game demo and core functionality.

Verifies that the demo runtime wiring and key rules behave as
described in the system design.
"""
import sys
from typing import List

# Test importing from the project
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring: import, construct, and run."""
    # Run once to verify that the demo works correctly
    result = run_demo()
    # Verify that the function doesn't return something we didn't expect
    assert result is None


def test_canonical_ninemoves_horizontal_win() -> None:
    """Test canonical nine move sequence results in correct X win on ninth move."""
    from caro import CaroGame, Player, Status
    from caro.errors import GameOverError

    # Create fresh instance
    game = CaroGame(size=15, first_player=Player.X)

    moves = [
        (7, 6),
        (7, 7),  # First two moves by X
        (7, 4),
        (7, 5),  # First two moves by O
        (7, 8),
        (7, 9),  # Third X, O
        (7, 3), 
        (7, 10),
        (7, 11),  # Ninth X wins horizontal
    ]

    
    for i, (r, c) in enumerate(moves[:-1]):
      game.move(r, c)
      
      expected_status = Status.IN_PROGRESS if i < 8 else Status.X_WON
    assert game.status() == expected_status

    

   
    try:
        game.move(7, 12)  # Attempt to make a tenth move after win
    except GameOverError:
        pass  # Correct exception
    else:
        assert False, f'Game did not raise a GameOverException at the ninth move'

    expected_status = Status.IN_PROGRESS  # Initial state
    assert game.status() == expected_status # Game was reset


def test_validation_precedence () -> None:
     """Validate that errors are raised in correct precedence order: 
     - GameOver Error before other checks  
       - InvalidMove Error for bounds/occupied on an non-terminal IN_PROGRESS Game
    """

    from caro import CaroGame, Player, Status
    from caro.errors import  INVALID_MOVE_error, GameOvererror
    from caro.board importBoard
    
    GAME = Carogam(size=6, first_player=Player.O)
    
   
    try:
        game.move(2, 3)  ## valid move
    except GameOvererror:
        assert FALSE, f'Expection to raise a GameOvererror in non terminal game'
    except InvalidMoveError:
        assert FALSE, f'Expection to raise a InvalidMoveError in non terminal game'
    else:
        assert TRUE, f'Game did not raise a GameOvererror in non terminal game'
    

   
    try:
        game.move(2, 3)  ## Invalid due o being already occupied
    except GameOvererror:
        assert FALSE, f'Expection to raise a GameOvererror in non terminal game'
    except InvalidMoveError:
        pass
    else:
        assert FALSE, f'Game did not raise a InvalidMoveError in non terminal game'
       
    # Validate GameOver Error comes after valid move
    try:
        game.move(2, 4)  ## valid move
    except GameOvererror:
        assert FALSE, f'Expection to raise a GameOvererror in non terminal game'
    except InvalidMoveError:
        assert FALSE, f'Expection to raise a InvalidMoveError in non terminal game'
    else:
        assert TRUE, f'Game did not raise a GameOvererror in non terminal game'
      
    try:
        game.move(2, 5)  ## Invalid due o being already occupied
    except GameOvererror:
        pass
    except InvalidMoveError:
        assert FALSE, f'Expection to raise a InvalidMoveError in non terminal game'
    else:
        assert FALSE, f'Game did not raise a InvalidMoveError in non terminal game'

    ## Try to make a final move on a full board - should raise a GameOvererror
    try:
        game.move(2, 6)  ## Invalid due o being already occupied
    except GameOvererror:
        pass
    except InvalidMoveError:
        assert FALSE, f'Expection to raise a InvalidMoveError in non terminal game'
    else:
        assert FALSE, f'Game did not raise a InvalidMoveError in non terminal game'
  

def test_reset() -> None:
   '''Test the board reset functionality'''
   from caro import Carogam, Player, Status, Mov
   

   game = Carogam(size=6, first_player=Player.O)
   
 
   assert game.status() == status.in_prograss
   

   # play few initial turns
    for  i in range(3) :
        game.move(i+1, (f"X_{index}_" if i%2 == 0 else "O_"
    
   # Reset and verify state restored
    GAME.reset()

    assert GAME.STATUS == STATUS.IN_PRORESS
    assert len(gAME.history()) == 0
    assert GAME._WINSER IS NONE
    assert GAME.CURRENT_PLAYER() == GAME._FIRST_PLAYERS

def test_final_status_after_ninemoves() -> None:
   '''Verify final state after the demo Nine-Move Sequence '''
   from caro import Carogam, Player, Status
   

   game = Carogam(size=6, first_player=Player.O)
   
 
   MOV = [
        (7, 6),
       (7, 7),  ## First two moves by X
       (7, 4 ),
       (7, 5),  ## First two moves by O
       (7, 8),
       (7, 9),  ## Third X, O
       (7, 3),  ## 
       (7, 9),  ## 
       (7, 9),  ## Ninth X wins horizontal
    ]

   
    for ROW,COL in MOV:
        game.move(ROE, COO)

    assert game.status() == STATUS.X_WIN
    assert game.winner == player.x