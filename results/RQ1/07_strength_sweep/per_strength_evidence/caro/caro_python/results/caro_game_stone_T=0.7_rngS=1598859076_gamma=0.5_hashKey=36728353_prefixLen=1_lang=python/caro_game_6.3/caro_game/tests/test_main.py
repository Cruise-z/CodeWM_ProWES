""" Automated tests for the Caro game runtime and core rules.

These tests validate:
1. The runtime wiring via Main.run_demo()
2. Core rule behaviors including validation precedence,
   canonical nine-move horizontal win, and reset functionality
3. Error handling for game-over and invalid moves

Tests are deterministic and headless, focusing on protocol compliance
and functional correctness of the domain logic.
"""

import sys
from typing import List

# Test import statements as per protocol
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the runtime wiring by running the demo and asserting final state."""
    # Capture stdout for verification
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
    
    # First, create a winning situation
    moves = [(0, 0), (1, 0), (2, 0), (3, 0), (4, 0)]  # Win for X
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting to make a move after game over should raise GameOverError
    try:
        game.move(5, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Now test with a normal game in progress
    game.reset()

    # Out of bounds should raise InvalidMoveError
    try:
        game.move(-1, 0)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Attempt to place on an occupied space
    game.move(0, 0)  # First move
    try:
        game.move(0, 0)  # Same space again
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Verify that state has not been modified
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Player O's turn after X plays first


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win behavior."""
    game = CaroGame(first_player=Player.X)
    
    # Moves that lead to an X win on ninth move
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2)   # Player X - completes horizontal win
    ]
    
    expected_status_before_win = Status.IN_PROGRESS
    expected_status_after_win = Status.X_WON
    expected_history_length = 9

    for i, (row, col) in enumerate(moves):
        current_turn = game.current_player()
        game.move(row, col)
        
        if i < expected_history_length - 1:  # Not the last move
            assert game.status() == expected_status_before_win
            assert game.winner() is None
        else:  # Last move triggers win
            assert game.status() == expected_status_after_win
            assert game.winner() == Player.X

    # Final status and winner should match expectations
    assert game.status() == expected_status_after_win
    assert game.winner() == Player.X
    
    history = game.history()
    assert len(history) == expected_history_length
    assert all(isinstance(move, Move) for move in history)

    # Validate history content
    expected_moves = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 5, Player.X),
        Move(7, 8, Player.O),
        Move(7, 4, Player.X),
        Move(7, 9, Player.O),
        Move(7, 3, Player.X),
        Move(7, 10, Player.O),
        Move(7, 2, Player.X)
    ]
    
    assert history == expected_moves, f"History mismatch: got {history}, expected {expected_moves}"
 

def test_reset_behavior() -> None:
    """Test the reset functionality resets to clean initial state."""
    original_first_player = Player.O
    original_size = 15
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    # Play a few moves to get into non-empty state
    moves = [(0, 0), (1, 0)]  # Two moves
    for row, col in moves:
        game.move(row, col)
    
    history_before_reset = game.history()
    board_before_reset = game.board()

    # Reset
    game.reset()

    # After reset, state must match the constructor
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == original_first_player
    assert game.history() == []
    
    board_after_reset = game.board()
    assert len(board_after_reset) == original_size
    assert len(board_after_reset[0]) == original_size
    assert all(cell is None for row in board_after_reset for cell in row)
    
    # Verify that the board is indeed a copy and not reference
    assert board_before_reset != board_after_reset
    
    # Verify that the internal history list is different object
    assert game.history is not history_before_reset


def test_initialization_consistency_with_defaults() -> None:
    """Test default values in constructor."""
    default_game = CaroGame()
    assert default_game.status() == Status.IN_PROGRESS
    assert default_game.current_player() == Player.X
    assert len(default_game.history()) == 0
    assert all(cell is None for row in default_game.board() for cell in row)
    
    expected_size = 15
    assert len(default_game.board()) == expected_size
    assert len(default_game.board()[0]) == expected_size
    
    specified_game = CaroGame(size=10, first_player=Player.O)
    assert specified_game.status() == Status.IN_PROGRESS
    assert specified_game.current_player() == Player.O
    assert specified_game.board() != default_game.board()


def test_final_state_determinism() -> None:
    """Test final state deterministically equals expected outcome."""
    from caro import CaroGame, Player, Status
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
    
    expected_status = Status.X_WON
    actual_status = game.status() 
    assert actual_status == expected_status, f"Expected {expected_status.value}, got {actual_status.value}"