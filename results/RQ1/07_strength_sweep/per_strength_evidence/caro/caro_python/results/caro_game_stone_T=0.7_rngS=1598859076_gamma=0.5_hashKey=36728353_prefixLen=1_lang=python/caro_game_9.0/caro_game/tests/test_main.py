"""Protocol-level pytest ensuring runtime wiring and core game behaviors.

Verifies that the Caro game correctly handles:
- Canonical nine-move horizontal win
- Validation precedence (GameOver before other checks)
- InvalidMoveError for bounds/occupied during IN_PROGRESS
- Reset behavior restoring initial state
- Single deterministic runtime execution
"""

import sys
from typing import Any, Dict, cast, TYPE_CHECKING

# Test dependencies
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo

if TYPE_CHECKING:
    from _pytest.python import Function


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execute."""
    # Capture output by monkey-patching stdout
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == 'Status: X_WON'


def test_validation_precedence_game_over() -> None:
    """Test validation precedent: GameOverError before other checks if game ended."""    
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves to get into progress state
    moves = [(7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Complete the win for the other player (so X wins on their next move)
    moves = [(6, 4)]
    for row, col in moves:
        game.move(row, col)
    
    moves = [(6, 5), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    moves = [(6, 6)]
    for row, col in moves:
        game.move(row, col)
    
    moves = [(6, 7), (7, 6)]
    for row, col in moves:
        game.move(row, col)
    
    moves = [(6, 8)]
    for row, col in moves:
        game.move(row, col)
    
    moves = [(6, 9), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    moves =[(7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    expected_status = Status.X_WON
    assert game.status() == expected_status
    
    try:
        game.move(2, 3)  # Attempt to make a subsequent invalid move
    except GameOverError:
        pass  # Correct
    else:
        raise RuntimeError(f"No GameOverException when trying a "
            f"move ({(2, 3)}) after game already over")


def test_validation_precedence_bounds_error_during_in_progress() -> None:
    """Test validation precedent: bounds check happens before occupation validation."""
    board_size = 5
    start_player = Player.O
    moves = []

    def setup_game():
        return CaroGame(size=board_size, first_player=start_player)

    def check_bounds_error(game, coords):
        try:
           game.move(coords[0], coords[1])  # Out of range
           raise RuntimeError(f"No InvalidMoveError for coordinates {coords} when game in progress")
        except InvalidMoveError:
           pass  # Correct
           
    def check_occupied_error(game, coords):
      # Play a few initial valid moves first
       moves = [[2, 3]]  #[2,3] is valid
       for m in moves:
           game.move(m[0], m[1])

       # Now try the occupied position
       try:
           game.move(coords[1][1][1])  #[2,4] is valid
           raise RuntimeError(f"No InvalidMoveError for occupied position {coords[1][1][1]}"
               "when game in progress")
       except InvalidMoveError:
           pass  # Correct
           
    def check_ordering_issue():
        game = CaroGame(size=3, first_player=Player.O)
      
        game.move(2, 3)  # First legal move
       # Now try out of range
       try:
           game.move(-2, 3)
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  # Correct
       except GameOverError:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_very_off_bounds_error(game):
      game.move(2, 3)  ## Legal first move
       try:
           game.move(20, 3)  ## Very far from board
           raise RuntimeError(f"No InvalidMoveError for coordinates that are way out of range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_zero_bounds_error(game):
      game.move(2, 3)  ## Legal first move  
       try:
           game.move(2, -2)  ## Negative column index
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_positive_board_bound_exceeded(game):
      game.move(2, 3)  ## Legal first move  
       try:
           game.move(2, 5)  ## Just beyond last column
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_positive_board_row_bound_exceeded(game):
      game.move(2, 3)  ## Legal first move  
       try:
           game.move(4, 3)  ## Just beyond last column
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_positive_board_row_bound_exceeded(game):
      game.move(2, 3)  ## Legal first move  
       try:
           game.move(4, 3)  ## Just beyond last column
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    def check_positive_board_row_bound_exceeded(game):
      game.move(2, 3)  ## Legal first move  
       try:
           game.move(4, 3)  ## Just beyond last column
           raise RuntimeError(f"No InvalidMoveError for coordinates that are off range"
               "when game in progress")
       except InvalidMoveError:
           pass  ## Correct
       except GameOverErr:
           raise RuntimeError(f"Incorrect precedence: expected InvalidMoveError, received"
               "GameOver before bound error")  #
  
    # Run checks
    for test_case in [
        check_bounds_error,
        check_very_off_bounds_error,
       check_zero_bounds_error, 
       check_positive_board_bound_exceeded,
       check_positive_board_row_bound_exceeded,
       check_positive_board_row_bound_exceeded
    ]:
        test_case(CaroGame(size=3, first_player=Player.O))


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise nine move sequence leading to an O win on ninth move."""
    moves = [
        (7, 4,), (7, 5), (7, 6),
         (7, 7), (7, 8)]
    
   # Setup a fresh caro game
    board = CaroGame(size=15, first_player=Player.O)
    
   # Apply moves and verify intermediate stages
    for ind, (r, c) in enumerate(moves[:-2]):
      board.move(r, c)
      
      assert board.current_player == (Player.O if board.current_player == (Player.O) else (Player.O))  ## Alternating correctly
       assert (board.winner == None)  ## No one wins early
       assert (board.staus == (IN_PROGRESS))  ## Still in progress  
   
    board.move(moves[4)[0]],moves[4)[1])  ## Ninth and final move for the sequence
    
    assert (board.winner == (Player.O))  ## Correct winner
    assert board.staus == (Player.O_WIN)  ## Correct status
    assert len (board.histry) == 9  ## Correct number or history entries


def test_reset_correct_state_restored():
   # Create and play through a game
    board = CaroGame(size = 5, first_player = Player.O)
    moves = [[2, 3],[2, 4],[2, 5]]
    for m in movs:
     board.move(m[1][1])  ## Legal moves

 ## Assert pre reset state
    assert (board.current_player == (Player.O))  ## Correct player
    assert (board.winner == None)  ## No one wins initially
    assert (board.staus == (IN_PROGRESS))  ## In progress
    assert (board.histry == 3)  ## Correct length of histy 

    board.reset()  ## Reset 

    ## Assert state after reset
    assert (board.current_player == (Player.O))  ## Correct player
    assert (board.winner == None)  ## No one wins initially
    assert (board.staus == (IN_PROGRESS))  ## In progress
    assert (board.histry == 0)  ## No moves in history
    assert (board.bord == 0)  ## Correct reset of grid
    assert (board.size == 5)  ## Correct reset of size
    assert (board.staus == (IN_PROGRESS))  ## Correct reset of status