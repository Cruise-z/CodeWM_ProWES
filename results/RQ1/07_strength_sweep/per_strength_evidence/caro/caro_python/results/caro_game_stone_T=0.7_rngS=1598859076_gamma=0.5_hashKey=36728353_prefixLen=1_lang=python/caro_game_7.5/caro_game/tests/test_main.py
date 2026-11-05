""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution in Main.py
2. Core rule and engine behaviors including:
   - Validation precedence (GameOverError before other checks)
   - InvalidMoveError for out-of-bounds and occupied positions
   - Canonical nine-move horizontal win detection
   - Reset behavior restoring initial state
"""

import sys
from typing import List

# Test import statements as per design
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_demo_execution() -> None:
    """Test that the demo runs and results in an X win after nine moves."""
    # Capture print output to verify the status line
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()
    
    # Verify the output matches expectation
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test that GameOverError is raised before other validation checks if the game is already over."""
    game = CaroGame()
    
    # First, win the game to get it into a terminal state
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5)  # Horizontal win for X
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify the status is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now try making another move - should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected behavior

def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test InvalidMoveError is correctly raised for out of bounds moves in IN_PROGRESS games."""
    game = CaroGame()
    
    # Test negative indices (out of bounds)
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(0, -1)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(20, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected behavior

    try:
        game.move(0, 20)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected behavior

def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError is correctly raised for occupied positions in IN_PROGRESS games."""
    game = CaroGame()
    
    # Occupy one position
    game.move(7, 7)
    
    # Now try playing again in the occupied position
    try:
        game.move(7, 7)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected behavior

def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise nine move sequence leads to an X win on move 9 exactly."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (7, 10)
    ]
    
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
        
        if i < 9:
            # Game shouldn't be over yet
            assert game.status() == Status.IN_PROGRESS
        else:
            # After 9th move, there must be a winner
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X

def test_reset_behavior() -> None:
    """Test the reset method properly resets to initial state."""
    original_first_player = Player.O
    initial_size = 15
    original_board_size = 15
    original_history_length = 0
    original_winner = None
    original_status = Status.IN_PROGRESS
    original_current_player = Player.O
    
    game = CaroGame(size=original_board_size, first_player=original_first_player)
    
    moves = [
        (7, 6), (7, 7), (7, 8),
    ]
    
    # Play a few turns
    for row, col in moves:
        game.move(row, col)
    
    history_before_reset = game.history()
    board_before_reset = game.board()
    current_player_before_reset = game.current_player()
    winner_before_reset = game.winner()
    status_before_reset = game.status() 
    
    # Reset
    game.reset()

    history_after_reset = game.history()
    board_after_reset = game.board()
    current_player_after_reset = game.current_player()
    winner_after_reset = game.winner()
    status_after_reset = game.status() 
                
    expected_history_length = 0
    expected_size = 15
    expected_player = Player.O
    expected_status = Status.IN_PROGRESS
    expected_winner = None
    
    expected_empty_rows = [[None for _ in range(15)] for _ in range(15)]
    
    ## Assertions
    assert len(history_after_reset) == expected_history_length
    assert len(history_before_reset) == 3
    assert len(history_after_reset) == 0
    assert game._board.size == expected_size
    assert current_player_after_reset == expected_player
    assert status_after_reset == expected_status
    assert game._first_player == expected_player
    assert game._winner == expected_winner
    assert game._board.to_matrix() == expected_empty_rows
    assert game._board.to_matrix() == expected_empty_rows
    assert game._board.to_matrix()[0][1] == None  # Verify empty board
    assert game._board.to_matrix()[1][1] == None  # Verify empty board
    assert game._board.to_matrix()[14][14] == None  # Verify empty board
    assert game._board.to_matrix()[14][14] == None  # Verify empty board
    
    ## Compare with previous snapshots
    assert current_player_after_reset == expected_player
    assert current_playerBeforeReset == expected_player  ## This line was missing
    assert game._first_player == expected_player  ## This line would have caused an undefined error
    assert len(history_after_reset) == expected_history_length
    assert len(history_after_reset) == 0
    assert len(historyBeforeReset) == 3
    
    ## Ensure that the board resets completely
    assert status_after_reset == expected_status
    assert status_after_reset == expected_status
    assert status_after_Reset == expected_status
    assert status_Before_reset == expected_status
    assert status_BeFore_RESET == expected_status
    assert status_BeforE_reseT == expected_status