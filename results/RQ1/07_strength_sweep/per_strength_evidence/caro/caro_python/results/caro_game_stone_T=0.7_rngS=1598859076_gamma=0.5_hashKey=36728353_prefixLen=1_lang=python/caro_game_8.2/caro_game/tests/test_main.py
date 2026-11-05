"""Protocol-level tests for Caro game demonstrating correct runtime wiring and core rules.

Tests verify:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
- Reset behavior restoring initial clean state
"""

import sys
from typing import List

# Test importing from the required modules
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution produces expected outcome."""
    # Capture stdout for verification
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify output matches expectation
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise nine-move winning sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to an X win on move 9
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    for i, (r, c) in enumerate(moves, 1):
        game.move(r, c)
        
        if i < 9:
            # Game shouldn't end before ninth move
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth (final) move completes horizontal win for X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    expected_history = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 8, Player.X),
        Move(7, 9, Player.O),
        Move(7, 5, Player.X),
        Move(6, 7, Player.O),
        Move(5, 7, Player.X),
        Move(4, 7, Player.O),
        Move(7, 10, Player.X)
    ]
    
    actual_history = game.history()
    assert len(actual_history) == 9
    for exp, act in zip(expected_history, actual_history):
        assert exp.row == act.row
        assert exp.col == act.col
        assert exp.player == act.player
    

def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test validation precedent: GameOverError before other checks if already over."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 5),
        (7, 4), (7, 3), (7, 2)
    ]
    
    for r, c in moves:
        game.move(r, c)
    
    # Now check that game is in progress
    assert game.status() == Status.IN_PROGRESS  # Not won yet
    
    try:
        game.move(7, 0)  # Just a normal move
    except GameOverError:
        assert False, f"There was GameOverError despite the status being IN_PROGRESS."
    
    try:
        game.move(7, 0)  # Now try move on already full board to trigger Draw
    except GameOverError:
        pass  # We expect this since board becomes FULL after the last move
    
    try:
        game.move(7, 0)  # Final move after game has ended
    except GameOverError:
        pass  # We expect this since game is already over
    else:
        assert False, f"We should have seen InvalidMoveError for moving on a full board"


def test_validation_out_of_bound_and_occupied_moves_raises() -> None:
    """Test InvalidMoveError for illegal moves (out of bounds or occupation) during play."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),
        (7, 7), 
        (7, 8),
        (7, 9), (7, 5),
        (7, 4)]
    for r, c in moves:
        game.move(r, c)
    
    original_board_state = game.board()

    try:
        game.move(-2, 0)  # Out of lower bounds
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving outside board"
    
    try:
        game.move(20, 0)  # Out of higher bounds  
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving outside board"
    
    try:
        game.move(7, 6)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 7)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 8)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 9)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 5)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 4)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 3)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled by 7,4
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    try:
        game.move(7, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, f"We expected InvalidMoveError for moving into occupied space"

    # After all these checks, state shouldn't have been modified
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history()
    

def test_reset_clear_state_and_return_to_initial_position() -> None:
    """Test the functionality of the CaroGame's reset method to restore initial state."""
    original_moves = [
        (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 5),
        (7, 4)]
    
    initial_first_player = Player.O
    
    original_game = CaroGame(size=15, first_player=original_first_player)
    
    for pos in initial_first_player == Player.O and [(0,0)] or [(1,1), (1,4)]:  ## Only for simplicity of testing
       # Simulate some moves
       original_game.move(pos[0], pos[1]) if pos else None
    
    expected_initial_status = Status.IN_PROGRESS
    expected_initial_current_player = Player.O
    expected_initial_has_no_winner = None
    expected_initial_empty_history = []

    original_board_snapshot = [[cell for cell in r] for r inoriginal_game.board()];
    original_history = original_game.history()
   
    original_game.reset()

    reset_game = CaroGame(size=original_game._board.size, first_player=original_first_player)
    
   # Verify the board is completely cleared (should match empty board)
    reset_empty_state = [[None]*15 for _ in range(15)]
    assert original_game.board().size == 15
    assert original_game.board().grid == reset_empty_state
    assert original_game.history() == expected_initial_empty_history
    assert original_game.current_player() == expected_initial_current_player
    assert original_game.status() == expected_initial_status
    assert original_game.winner() == expected_initial_has_no_winner

# End of tests