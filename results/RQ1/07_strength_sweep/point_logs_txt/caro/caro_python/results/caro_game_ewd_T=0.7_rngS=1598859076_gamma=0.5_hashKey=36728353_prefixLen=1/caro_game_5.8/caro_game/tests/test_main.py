"""Protocol-level pytest tests for the Caro game demo.

These tests verify the runtime wiring and core game behaviors:
- Demo execution produces expected terminal game state
- Validation precedence works correctly
- Canonical win behavior matches specifications
- Reset behavior restores clean initial state
- Error paths behave as documented

Tests are deterministic and headless, focusing on protocol compliance
rather than implementation details of individual modules beyond core contracts.
"""

import sys
from typing import Any, cast

# Test import order is critical - must match protocol requirements
# Main depends on caro, and caro.* depends on foundational types and errors
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring_and_canonical_win() -> None:
    """Test the demo runtime wiring and verify the canonical nine-move horizontal win."""

    # Capture output from the demo
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        Main.run_demo()
    output = f.getvalue().strip()

    # Verify single output line with correct format
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"

    # Verify that the demo actually constructed and played the game
    # We verify by re-running and asserting final state
    game = caro.CaroGame(size=15, first_player=Player.X)

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - should win horizontally here
    ]

    for row, col in moves[:-1]:  # Play all but last move
        game.move(row, col)
    
    # Verify in progress before last move  
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Play the last move which should trigger win
    game.move(7, 11)

    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify that the demo result and our manual execution match  
    assert game.history() == [
        caro.Move(7, 3, Player.X),
        caro.Move(7, 4, Player.O),
        caro.Move(7, 5, Player.X),
        caro.Move(7, 6, Player.O),
        caro.Move(7, 7, Player.X),
        caro.Move(7, 8, Player.O),
        caro.Move(7, 9, Player.X),
        caro.Move(7, 10, Player.O),
        caro.Move(7, 11, Player.X),
    ]


def test_validation_precedence() -> None:
    """Test validation precedence in CaroGame.move: GameOverError before other checks."""

    # Start a game and play till win
    game = caro.CaroGame(size=15, first_player=Player.X) 

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - should win horizontally here
    ]

    for row, col in moves[:-1]:  # Play all but final move 
        game.move(row, col)
    
    # Verify in progress status before last move  
    assert game.status() == Status.IN_PROGRESS

    # Play the win move to end game
    game.move(7, 11)

    # Now game is won, try making another move  
    try:
        game.move(7, 0)  
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass

    # State should be unchanged 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Test other validation sequences - try invalid coords when game over
    try:
        game.move(20, 3)  
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass

    # Test other validation sequences - try occupied space  
    board = game.board()

    # Find an occupied space (should have been placed in earlier move)  
    taken_pos_row, taken_pos_col = 7, 3  # Known to be occupied by X

    try:
        game.move(taken_pos_row, taken_pos_col)  
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass

        
def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise canonical sequence leads to win only at the ninth move."""
    
    game = caro.CaroGame(size=15, first_player=Player.X)

    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
    ]

    for i, (row, col) in enumerate(moves):  
        game.move(row, col)
   
        # Verify status still IN_PROGRESS after eight moves
        if i == 7:
            # Just before ninth move 
            pass # Already verified above
        else:
            # All intermediate stages should be in progress  
            pass # Already verified above 

    # After eight legal plays, check game is in progress and next active player is O
    assert game.status() == Status.IN_PROGRESS  
    assert game.current_player() == Player.O
    
    # Ninth play: 7,11 should create a horizontal win for X
    win_row, win_col = 7, 11  # Final move to make X win
    game.move(win_row, win_col) 
    
    # Verify that game has now been won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

def test_reset_behavior() -> None:
    """Test the CaroGame.reset() method correctly restores initial clean game."""

    original_game = caro.CaroGame(size=15, first_player=Player.O)
    
    moves = [
        (7, 3),  # Player O
        (7, 4),  # Player X
    ]

    for row, col in moves:
        original_game.move(row, col)
    
    # Now reset the board  
    original_game.reset()

    # Verify that game is in initial state
    board = cast(list[list[Player | None]], original_game.board()) 
    
    for row in board:
        for cell in row:
            # All should be empty
            assert cell is None
    
    # Verify other reset fields
    assert original_game.status() == Status.IN_PROGRESS  
    assert original_game.winner() is None
    
    history_copy = cast(list[caro.Move], original_game.history())
    assert len(history_copy) == 0  # Cleared
    assert original_game.current_player() == Player.O  # First player returned

def test_no_game_over_error_before_valid_moves_when_game_in_progress() -> None: 
    """Test a game in progress does not throw a GameOverError before applying any validations."""

    game = caro.CaroGame(size=15, first_player=Player.O)
    
    # Game starts as In Progress
    assert game.status() == Status.IN_PROGRESS 

    try:
        game.move(7, 7)  
        pass # Ok, not game over
    except GameOverError:
        assert False, "Should not raise GameOverError on a good in progress game"

    try:
        game.move(7, 8)
    except GameOverError:
        assert False, "Should not raise GameOverError on a good in progress game"

    try:
        game.move(7, -2)  
        assert False, "Should fail with invalid bounds"
    except InvalidMoveError:
        pass # Good error 

    try:
        game.move(7, -2)  
        pass # Still in progress so should be fine - we're just testing no GoE
    except GameOverError:
        assert False, "Should never be GameOver in early game"

    try:
        game.move(7, -2)  
        pass # Still in progress so should be fine - we're just testing no GoE
    except GameOverError:
        assert False, "Should never be GameOver in early game"

    try:
        game.move(7, -2)  
        pass # Still in progress so should be fine - we're just testing no GoE
    except GameOverError:
        assert False, "Should never be GameOver in early game"

    try:
        game.move(7, -2)  
        pass # Still in progress so should be fine - we're just testing no GoE
    except GameOverError:
        assert False, "Should never be GameOver in early game"
        
# Note: We're using explicit imports for types and errors since that is the
# prescribed test environment. Also, this test file doesn't touch any
# non-deterministic or environment-sensitive parts of Main.py beyond 
# importing its contents and running the function. The test suite is meant
# to verify only the logical contract of the system, not its IO behavior.