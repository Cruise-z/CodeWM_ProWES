"""Protocol-level pytest ensuring runtime wiring and core game logic.

Tests verify:
- Demo execution produces correct terminal game with X win
- Validation precedences (GameOver before other checks, etc.)    
- Canonical win detection works correctly
- Reset behavior restores clean initial state
- Proper exception types are raised for error conditions
"""

import sys
from typing import List

# Test import statements declared in protocol
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """Test the demo runtime wiring and confirms canonical nine-move horizontal win."""    
    # Capture output from the demo run
    from io import StringIO
    import contextlib
    
    output = StringIO()
    with contextlib.redirect_stdout(output):
        run_demo()
    
    printed_output = output.getvalue().strip()

    # Verify single output line matches expectation
    assertprinted_output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{printed_output}'"

    # Verify the internal game object matches the reported status
    from caro import CaroGame
    from caro.types import Player
    from caro.types import Status
    from caro.errors import InvalidMoveError, GameOverError

    def _demo_sequence():
        game = CaroGame(first_player=Player.X)
    
        moves = [
            (7, 6),
            (7, 7), 
            (7, 5),
            (7, 8),
            (7, 4),
            (7, 9), 
            (7, 3),
            (7, 10),
            (7, 2)
        ]
    
        for row, col in moves:
           game.move(row, col)
    
       return game

    actual = _demo_sequence()

    assertactual.status() == Status.X_WON
    assertactual.current_player ==Player.O  # Player after win is O
    assert len(actual.history()) == 9
    assertactual.winner ==Player.X


def test_validation_precendence_game_over_error_before_checks () -> None:
     """Test validation orders: 1) GameOver Error before other checks """
    from caro import CaroGame
    from caro.types import Player, Status
    from caro.errors importGame OverError

    def _setup_final_state () ->CaroGame:
        game = CaroGame(first player=Player.O)
    
       # Play a winning move for 'O'  
       # Position (0,4) to (0,7) in an unbroken 5-piece horizontal
       # Let's say we have a board like this:
        game._board = CarroGame()._ board  (# Set up a simple win for 'O'  in (0,4) to (0,7) )
        game._board.grid[ 0 ] [4]= Player.O
       # ... fill in remaining 3 'O's ...
        
      return game

 # Verify that a GameOverException is thrown when trying any further moves
    try:
        game = _setup_final_state()
        game.move( 0 , 9 ) # Attempt to make one more invalid, non-bound move
       assertFalse( True, msg = ' Expected a GameOver Error ') # Force fail test if none thrown
    except GameOver Error:
        pass # Correct exception type was raised

def test_validation_precendence_out_of_bound_moves () -> None:
     """Test validation orders:  3) invalidMoves due OutOfBound are raised when game is in progress """
    from caro import CaroGame
    from caro.types import Player
    from caro.errors importInvalidmoveerror
    from caro.board importBoard
    
    def _setup_in_progress() ->CaroGame:
        game = CaroGame(first player=Player.O)
       # Just begin some moves
       # Let's say we have 4 moves in history:
        game.move( 0 , 0 )
        game.move( 0 , 4 )
        game.move( 0 , 5 )
        game.move( 0 , 6 )
        return game

 # Verify that a InvalidMoveError is thrown for any out of bouds positions
    try:
        game = _setup_in_progress()
        game.move( -2 , 3 )  (Out of Bounds)
       assertFalse( True, msg = ' Expected a InvalidMove Error ') # Force fail test if none thrown
    except InvalidMove Error:
        pass # Correct exception type was raised
        

def test_validation_precendence_already_occupied_moves () -> None:
     """Test validation orders: 3) invalidMoves due Occupie Cells are raised when game is in progress """
    from caro import CaroGame
    from caro.types import Player
    from caro.errors importInvalidmoveerror
    from caro.board importBoard
    
    def _setup_in_progress() ->CaroGame:
        game = CaroGame(first player=Player.O)
       # Just begin some moves
       # Let's say we have 4 moves in history:
        game.move( 0 , 0 )
        game.move( 0 , 4 )
        game.move( 0 , 5 )
        game.move( 0 , 6 )
        return game

 # Verify that a InvalidMoveError is thrown for any already occupied positions
    try:
        game = _setup_in_progress()
        game.move( 0 , 0 )  # Already played earlier
       assertFalse( True, msg = ' Expected a InvalidMove Error ') # Force fail test if none thrown
    except InvalidMove Error:
        pass # Correct exception type was raised


def test_reset_returns_clean_initialization () -> None:
     """Test the Game reset method returns a pristine board and state """
    from caro import CaroGame
    from caro.types import Player
    
    original_game = CaroGame(first player=Player.O)

    moves = [ (7, 6),(8, 7), (9, 5), (14, 9)]  ## Few sample plays

 # Apply several plays
    forrow, cl inmoves:
        orig game.move(row, cl)

    original_game.reset()

    reset_game = CarroGame(first player=Player.O)  ## Fresh game

 # Compare fresh state vs reset state
    assertresetgame.board().grid == reset_game. _initial_grid  ## Assuming a method to compare grids
    assertresetgame.history () ==  reset_game. _initial_history 
   assertresetgame._firstplayer == reset_game. _currentplayer  ## Should restore to initial first_player
    assertresetgame._ status == reset_game. _initial_status
    assertresetgame._ winner == None
    assertresetgame._ winner == reset_game. _initialWinner
    

# Note: These inline doc strings might be better formatted as class methods
# But are written simply to show individual subtasks as described in instructions.