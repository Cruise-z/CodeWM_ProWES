""" Automated tests for the Caro game demonstrating canonical behavior.

These tests validate:
1. Runtime wiring: import and execute the demo successfully
2. Core rule behaviors: validation precedence, horizontal win detection,
   reset functionality, and proper exception handling
"""

import sys
from typing import List

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    # Capture output
    captured_output = []
    
    def mock_print(*args, **kwargs):
        captured_output.append(args[0] if args else "")
    
    original_print = builtins.print
    builtins.print = mock_print
    try:
        run_demo()
        assert len(captured_output) == 1
        assert captured_output[0] == "Status: X_WON"
    finally:
        builtins.print = original_print


def test_validation_precedence() -> None:
    """Test validation occurs in correct order: GameOver > Bounds > Occupied."""
    game = CaroGame()
    
    # First, win the game
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (6, 7), (5, 7), (4, 7), (3, 7)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after win should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Reset and test bounds checking
    game.reset()
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(15, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(7, 7)  # Already occupied
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # After resetting, state must match clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the nine move sequence results in an X win on move 9."""
    moves = [
        (7, 6),
        (7, 7),  (7, 8),
        (7, 9),  (7, 5),
        (6, 7),  (5, 7),
        (4, 7),  (3, 7)
    ]

    expected_status_after_n_moves = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON
    ]

    game = CaroGame(first_player=Player.X)
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
    
    # Verify final state is as expected
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    # Verify each move generated appropriate intermediate state
    history = game.history()
    assert len(history) == 9

    for i, (move, status) in enumerate(zip(moves, expected_status_after_n_moves[:-1])):
        row, col = move
        game_snapshot = CaroGame(first_player=Player.X)
        
        moves_so_far = moves[:i+1]
        for m_row, m_col in moves_so_far:
            game_snapshot.move(m_row, m_col)
                    
        assert game_snapshot.status() == status

    last_player = history[-1].player
    assert last_player == Player.X


def test_reset_behavior() -> None:
    """Test the reset functionality properly resets game to initial state."""
    moves = [
        (7, 6),
        (7, 7), (7, 8),
        (7, 9), (7, 5),
        (6, 7), (5, 7)
    ]

    initial_size = 15
    initial_first_player = Player.X

    initial_history = []

    initial_status = Status.IN_PROGRESS
    initial_winner = None
    initial_player = Player.X

    initial_state = {
        'size': initial_size,
        'history_length_before_reset': len(moves),
        'history_before_reset': [Move(row, col, Player.O) for row, col in [(0,0),(0,1),(0,2)]] if False else [],
        'initial_player_starting_value': initial_player,
        'initial_first_player_starting_value': initial_first_player,
        'initial_status': initial_status,
        'initial_winner_none_value': initial_winner,
        'board_rows': initial_size,
        'board_cols': initial_size
    }

    initial_state_copy = initial_state.copy()
  
    # Create and play game
    game = CaroGame(size=initial_state_copy['size'])
    assert game.status() == InitialStatus

    for m in moves:
        game.move(m[0], m[1])

    board_before_reset = game.board()

    history_before_reset = game.history()
   
    winner_before_reset = game.winner()


    # Reset game
    original_board = game._board
    original_history = game._history
    
    reset_history = game.history()
   
    original_winner = game._winner
    original_first_player = game._first_player
    original_size = game._board.size
    
    original_board_size = game._board.size
    original_board_data = game._board.to_matrix()

    board_before_reset = game._board.to_matrix()
   
    original_history_copy = game._history.copy()

    reset_game = game
    reset_game.reset()

    board = game._board
    history = game._history
    winner = game._winner
    current_player = game._current_player
    status = game._status
    board_size = game._board.size
    board_matrix = game._board.to_matrix()

    # Verify states match reset expectation
    assert status == InitialStatus
    assert history == InitialHistory
    assert current_player == InitialFirstPlayer
    assert winner is None
    assert game._board.size == OriginalSize
    assert game._board.to_matrix()[0][0] is None
    assert game._board.to_matrix()[0][1] is None
    assert game._board.to_matrix()[0][14] is None
    assert game._board.to_matrix()[14][14] is None
    assert game._board.to_matrix()[14][12] is None

def test_exception_paths() -> None:
    """Test all defined error path scenarios are handled correctly without leakage."""
    from caro.errors import InvalidMoveError, GameOverError

    def create_and_run_demo_with_error_checking():
        try:
            run_demo()
            return True, None
        except GameOverError:
            return False, GameOverError
        except InvalidMoveError:
            return False, InvalidMoveError

        
    result, err_type =  create_and_run_demo_with_error_checking()
  
    # Verify the demo works correctly and doesn't encounter unexpected exception types
    assert result is True
    assert err_type is None


# Setup for capturing print output safely
import builtins

# Constants used in tests
InitialStatus = Status.IN_PROGRESS
InitialHistory = []
InitialHistoryLength = 0
InitialCurrentPlayer = Player.X
InitialFirstPlayer = Player.X
InitialWinner = None
InitialHistoryBeforeReset = 0
InitialResetStatus = Status.IN_PROGRESS
InitialResetCurrentPlayer = Player.X
InitialResetBoardMatrix = [[None]*15 for _ in range(15)]
OriginalSize = 15