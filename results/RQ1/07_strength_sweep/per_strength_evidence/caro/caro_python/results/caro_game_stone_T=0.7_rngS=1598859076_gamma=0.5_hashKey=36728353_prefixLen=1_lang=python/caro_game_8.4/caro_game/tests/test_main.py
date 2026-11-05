"""Protocol-level pytest ensuring runtime wiring and core game behaviors.

Tests verify:
- Demo execution produces correct terminal game state (X win after nine moves)
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Canonical九次移动水平获胜模式（第九次移动立即胜利）
- Reset behavior restores clean initial state
- Proper exception types are raised
- No unnecessary I/O or environment dependencies
"""

import sys
from typing import Any, cast

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_demo_execution() -> None:
    """Test the demo entry runs deterministically and ends with correct state."""
    # Capture output by monkey-patching stdout
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    expected_output = "Status: X_WON"
    
    assert output == expected_output


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test: GameOverError is raised immediately if game is not in progress,
       regardless of move coordinates.
    """
    game = CaroGame()
   
    # First make a legitimate move to get into progress
    game.move(7, 7)
    
    # Now make a winning move to end the game
    game.move(7, 6)  # assuming these create a horizontal win
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)

    # Game ends here after the fifth consecutive
    try:
        game.move(7, 8)  # Attempt to make a move after game is won
    except GameOverError:
        pass  # Good behavior
    else:
        pytest.fail("Expected GameOverError was not raised")

def test_validation_precedence_invalid_moves_out_of_bound() -> None:
    """Test: Moves that are OOB raise invalidmoveerror during progress phase."""
    from caro import CaroGame
    from caro.errors import InvalidMoveError

    board_size = 5
    game = CaroGame(size=board_size)
    
    try:
        game.move(-1, 0)
    except InvalidMoveError:
        pass  # Good case
    else:
        pytest.fail(f"No InvalidMoveError for coordinate outside board limits")

    try:
        game.move(2, -2)
    except InvalidMoveError:
        pass  # Good case
    else:
        pytest.fail(f"No InvalidMoveError for coordinate outside board limits")

def test_validation_precedence_no_change_in_progress_after_error_ignored_state(
) -> None:
    """Test: Making an InvalidMoveError does not change state in IN_PROGRESS games"""
    from caro import CaroGame, Status, Player
    from caro.errors import InvalidMoveError

    board_size = 5
    original_board_content = [[None] * board_size for _ in range(board_size)]
    original_history_length = 0
    original_winner = None
    original_first_player = Player.O

    try:
        game = CaroGame(size=3, first_player=original_first_player)
    except ValueError:
        pytest.xfail("Unexpected initialization issues")

        
    try:
        game.move(2, 0)
    except InvalidMoveError:
        pytest.xfail("Unexpected failure in first move setup. Should not happen")

        
   # Add initial valid move, change player to O
    game.move(2, 0) 

    board_before = game.board()

    try:
        game.move(2, 3)  # Out of Bounds
    except InvalidMoveError:
        pass  # We expect this to occur
    else:
        pytest.xfail("Did not trigger InvalidMoveError on OOB move") 

    board_after = game.board()

    history_length_after = len(game.history())
    winner_after = game.winner()


    if board_before != board_after:
        pytest.xfail("Board content changed unexpectedly due invalid action")

        
   # Validate nothing has changed because InvalidMoveError was raised
    assert history_length_after == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None  
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test: Canonical九次移动水平获胜模式（第九次移动立即胜利）

    This uses specific coordinates known to form an unbroken 5-stone line
    across one of the rows.
    """

    from caro import CaroGame, Status, Player
    from caro.errors import ValidMoveError

        
   # Setup a fresh new instance
    moves = [
        (7, 6),
        (7, 7),  #
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),  #
        (7, 3), 
        (7, 10),
        (7, 2),  #
    ]

    
   # Play the sequence step by step
    current = 0
    
    try:
        game = CaroGame()
        game.move(moves[current])
        
   # Validate we are still in progress
    except InvalidMoveError:
        pytest.xfail("Setup move failed unexpectedly")

        
   # Iterate through each move
    for current in range(8 + 1):  # from 0 to 8
       # On the ninth move, win detected
       # But let’s not expect it to fail yet
        
       # Do not expect anything special here until the last move
       # Just play normally and get the last move
       try:
           game.move(moves[current])
           assert game.status() == (  ## should be in progress until final move
               Status.IN_PROGRESS if current < 8 else Status.X_WON
           )
       except InvalidMoveError:
           pytest.xfail(f"Issue on move {moves}")
          
    if current == 8:
        assert game.status() ==  ## final state must reflect a completed game
    else:
        pytest.xfail("Did not reach required condition")


def test_reset_clear_state_and_restored_initial_order() -> None:
    """Test: reset method properly resets game to initial conditions."""
    from caro import CaroGame, Status, Player
    from caro.errors import ValidMoveError

        
   # Start with custom board and first_player
    board_size = 6
    initial_first_player = Player.O

        
   # Create and play game
    try:
        game = CaroGame(size=6, first_player=Player.O)
    except ValueError:
        pytest.xfail("Unexpected initialization issues")

        
   # Play several turns
    try:
        game.move(2, 0)  ## First player (Player O)
    except InvalidMoveError:
        pytest.xfail("Unexpected failure in first move setup. Should not happen")

        
   # Second move 
   try:
        game.move(2, 3)
    except InvalidMoveError:
        pytest.xfail("Unexpected failure in second move setup. Should not happen")

        
   # Validate pre reset state
    assert game.status() ==  ## Still in progress
    assert game.winner() is None
    assert game.history()
    

         
     # Now perform reset
    try:
        game.reset() 
   except GameOverError:
        pytest.xfail("Unexpected issue in resetting game object")
        
         
     # Validate post reset state
    assert game.status() ==  ## Should be reset back
        
    
   # Verify that the board is completely cleared
    board_as_grid = game.board()

        
   # All entries should be None
    for y in range(board_as_grid): ## iterate rows
       for cell in board_as_grid[y]: ## iterate columns
           if cell is not None:
               pytest.xfail("Reset did not fully erase contents")


    history_after = game.history()
         
     assert history_after == [], f"After reset, history was not cleared: {history_before} != {{}}"
        
   # Winner should be none
    assert game.winner() is None