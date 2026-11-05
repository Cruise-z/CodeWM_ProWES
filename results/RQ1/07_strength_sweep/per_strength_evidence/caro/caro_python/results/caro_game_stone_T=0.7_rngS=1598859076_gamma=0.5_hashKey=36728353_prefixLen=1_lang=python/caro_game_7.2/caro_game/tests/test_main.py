"""Tests for the Caro game demo and core functionality.

These tests validate:
- Runtime wiring: import and execute the demo successfully
- Canonical win behavior:九次移动后水平获胜
- Validation precedence: GameOverError before other checks
- Reset behavior: 清除状态和历史

Tests use pytest and focus on protocol adherence and determinism.
"""
import sys
from typing import List

# Test importing the module that executes our demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """Test the demo runtime wiring and final outcome."""
    # Run the demo - it should succeed and print once
    original_stdout = sys.stdout
    from io import StringIO
    captured_output = StringIO()
    sys.stdout = captured_output

    try:
        run_demo()
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON", f"Expected 'Status: X_WON', but got '{output}'"

    finally:
        sys.stdout = original_stdout


def test_validation_precedence() -> None:
    """Test validation priorities: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)

    # First, win the game
    moves_to_win = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)  # Ninth move completes horizontal win for X
    ]
    for row, col in moves_to_win:
        game.move(row, col)

    # Now the game is won, trying any move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Good - we raised the expected error


def test_invalid_moves_do_not_change_state() -> None:
    """Test InvalidMoveError for bounds and occupied positions without changing state."""
    game = CaroGame(first_player=Player.X)

    # Play a few initial moves to get into the midgame
    initial_moves = [(0, 0), (1, 0)]  # These are valid moves
    for row, col in initial_moves:
        game.move(row, col)

    # Test move with out of bounds
    try:
        game.move(20, 0)
        assert False, "Should have raised InvalidMoveError for bounds"
    except InvalidMoveError:
        pass  # Good - we raised the error and state unchanged

    # State should be as it were after initial 2 moves
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Player after two moves

    try:
        game.move(0, 0)  # Already played
        assert False, "Should have raised InvalidMoveError for occupied position"
    except InvalidMoveError:
        pass  # Good - we raised the error and state unchanged

    # Final check: same state as after two moves
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the precise nine move sequence leads to an X win on ninth move."""
    game = CaroGame(first_player=Player.X)

    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8),
        (7, 9)  # Ninth - should create horizontal win for X
    ]

    for i, (row, col) in enumerate(moves, 1):

        if i < 9:
            # Moves 1-8 should not result in win
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS, f"After {i} moves, status should be IN_PROGRESS"

    # Ninth and final move must create a horizontal win for X
    last_player = game.current_player()
    game.move(moves[8][0], moves[8][1])  # Play ninth move
    assert game.status() == Status.X_WON, f"After nine.moves, status must be X_WON, not {game.status()}"
    assert game.winner() == last_player, f"Winner should be the last moving player (which was X)"
    
    

def test_reset_behavior() -> None:
    """Test the Game reset() method properly resets to initial state."""
    original_first_player = Player.O
    original_size = 12
    game = CaroGame(size=original_size, first_player=original_first_player)

    initial_history_length = 0
    initial_status = game.status()  # Should be Status.IN_PROGRESS
    initial_player = game.current_player()
    initial_winner = game.winner()


    moves = [(0, 0)]  # Play just one move to make history non-empty
    game.move(moves[0][0], moves[0][1])

    history_after_first_move = game.history()
    assert len(history_after_first_move) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None


    # Now reset the game
    game.reset()

    # After reset, check all aspects:
    # 0. History is cleared
    assert len(game.history()) == 0
    # 1. Status is in progress
    assert game.status() == Status.IN_PROGRESS
    # 2. No winners
    assert game.winner() is None
    # 3. Player is first_player restored
    assert game.current_player() == original_first_player
    # 4. The underlying board is clean and same dimensions
    board = game.board()
    assert len(board) ==  original_size
    assert len(board[0]) ==  original_size
    for row in board:
        for cell in row:
            assert cell is None