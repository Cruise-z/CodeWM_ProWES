"""Protocol-level pytest tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- Reset behavior restoring initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import sys
from typing import List

# Test imports
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and ends with X_WON status after nine moves."""
    # Capture stdout
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()

    # Verify single output line
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play four moves to fill first row
    for col in range(4):
        game.move(0, col)
    
    # Verify we're still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Attempt to make a move when game is already over (should raise GameOverError)
    try:
        game.move(0, 4)  # Won't actually win, test should fail
    except GameOverError:
        pass  # Correct exception
    else:
        assert False, "Should have raised GameOverError for attempt on finished game"

    # Now try making a move on an occupied space
    try:
        game.move(0, 0)  # Already filled
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, "Should have raised InvalidMoveError for occupied space"

    # Attempt to make a move on an off-board space
    try:
        game.move(-1, 0)  # Off-board
    except InvalidMoveError:
        pass  # Correct exception
    else:
        assert False, "Should have raised InvalidMoveError for off-board position"


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise canonical nine-move scenario leading to an X win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play the sequence: 0,0 through 0,7 (eight moves)
    for col in range(8):
        game.move(0, col)
    
    # Verify that the status is still IN_PROGRESS after eight moves
    assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move to make it win
    game.move(0, 8)
    
    # Verify that the win is detected correctly
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify that the last move is recorded in history
    history = game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 0
    assert history[-1].col == 8
    
    # Verify that the board shows a winning position
    board = game.board()
    for col in range(9):
        assert board[0][col] == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    game = CaroGame(first_player=Player.O)  # Start with O first
    moves = [(0, 0), (1, 0)]  # Two example moves
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify we've moved and updated game
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O  # Next player should be O
    assert game.winner() is None
    
    # Now reset the board
    game.reset()
    
    # Verify that everything is clean
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.O  # First player returned
    assert game.board()[0][0] is None  # Initial state
    
    # Verify we can make a fresh move after reset
    try:
        game.move(7, 7)
    except InvalidMoveError:
        assert False, "Should be able to make a fresh move after reset"

    # Verify that the board reflects the placement
    assert game.board()[7][7] == Player.O

def test_overlapping_moves_are_invalid() -> None:
    """Test overlapping move scenarios that should raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Play the very first move
    try:
        game.move(7, 7)
    except InvalidMoveError:
        assert False, "Should successfully place the very first move"
    
    # Now try playing the very same spot
    try:
        game.move(7, 7)
    except InvalidMoveError:
        pass  # Correct
    else:
        assert False, "Should raise InvalidMoveError for overlapping move on same spot"
        
    # Play a different spot to continue
    game.move(7, 8)
    
    # Verify the board looks how it should
    board = game.board()
    assert board[7][7] == Player.X
    assert board[7][8] == Player.O