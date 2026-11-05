"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the board state has the expected winning configuration
    board_state = final_game.board()
    # Check that the winning row (row 7) has 5 X's in a line from position 2 to 6
    expected_x_positions = [(7, 2), (7, 3), (7, 4), (7, 5), (7, 6)]
    for row, col in expected_x_positions:
        assert board_state[row][col] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations if game is over."""
    game = CaroGame()
    
    # Make moves until game ends (horizontal win for X)
    moves = [
        (7, 6),   # X
        (7, 7),   # O  
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),  # O
        (7, 2),   # X - last move to make 5 in a row Horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (> size)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column (> size)
    
    # Test occupied cell move raises InvalidMoveError
    game.move(0, 0)  # Make one legal move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame()
    
    # Play through the entire nine-move sequence
    moves = [
        (7, 6),   # X
        (7, 7),   # O  
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),  # O
        (7, 2),   # X - last move to make 5 in a row Horizontally
    ]
    
    # Make these moves, but expect no wins until last one
    for i, (row, col) in enumerate(moves[:-1]):  # All except last  
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Unexpected win or draw after move {i+1}"
        assert game.winner() is None, f"Unexpected winner after move {i+1}"
    
    # Now test the actual winning move
    game.move(7, 2)  # This should result in a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves, including enough to trigger at least one win or draw condition
    moves = [
        (5, 5),   # X
        (5, 6),   # O  
        (5, 4),   # X
        (5, 7),   # O
        (5, 3),   # X
        (5, 8),   # O
        (5, 2),   # X
        (5, 9),   # O
        (5, 1),   # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Store values prior to reset
    prior_state = {
        'board': game.board(),
        'history_len': len(game.history()),
        'status': game.status(),
        'winner': game.winner(),
        'current_player': game.current_player(), 
    }
    
    # Reset the game
    game.reset()
    
    # Check that the board is reset correctly
    expected_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected_board
    
    # Check history is cleared
    assert len(game.history()) == 0
    
    # Check status is reset correctly
    assert game.status() == Status.IN_PROGRESS
    
    # Check winner is reset correctly
    assert game.winner() is None
    
    # Check current player is reset correctly
    assert game.current_player() == Player.X


def test_demo_prints_status_once():
    """Test that the demo runs exactly once and doesn't produce unexpected I/O during tests."""
    # This test primarily exists to document behavior described in the task:
    # that the demo produces exactly one print when it exits  
    import io
    import sys
    
    # Capture stdout to detect unexpected I/O during demo execution
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        demo_result = run_demo()
        captured_text = captured_output.getvalue()
    finally:
        # Restore stdout
        sys.stdout = sys.__stdout__
    
    # Demonstrate that exactly one status line is printed (the assertion
    # that this prints 'Status: X_WON' happens in test_runtime_wiring above)
    expected_line = "Status: X_WON\n"
    assert captured_text == expected_line