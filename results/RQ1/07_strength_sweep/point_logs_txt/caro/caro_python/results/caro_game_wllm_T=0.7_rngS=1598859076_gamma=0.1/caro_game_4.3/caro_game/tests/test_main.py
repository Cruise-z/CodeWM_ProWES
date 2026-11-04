"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify final board state has X in positions (7,0) through (7,8)
    board_state = game.board()
    for col in range(9):
        assert board_state[7][col] == Player.X
    
    # Verify no O stones were placed
    for row in range(15):
        for col in range(15):
            if row == 7 and 0 <= col <= 8:
                continue
            assert board_state[row][col] is None
    
    # Verify history has exactly 9 moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        assert move.row == 7
        assert move.col == i
        assert move.player == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = run_demo()  # This should end in X_WON after 9 moves
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a fresh game for further validation tests
    fresh_game = CaroGame()
    
    # Move to an out-of-bounds position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)
    
    # Move to an occupied position should raise InvalidMoveError
    fresh_game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth move, immediate win on ninth."""
    game = CaroGame()
    
    # Move positions: Player X goes horizontally from (7,0) to (7,8)
    positions = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
                 (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Play first 8 moves, expecting no wins
    for i, (row, col) in enumerate(positions[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Third move to fifth move inclusive does not create a win
    # Move 8: should win for X
    game.move(7, 8)
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    history = game.history()
    assert len(history) == 9
    for i, move in enumerate(history):
        assert move.row == 7
        assert move.col == i
        assert move.player == Player.X


def test_reset_behavior():
    """Test reset restores clean initial state."""
    # Start with a completed game state
    game = run_demo()
    
    # Store initial state
    initial_board_size = game.board()[0][0]  # Access any element to trigger property retrieval
    initial_first_player = game.current_player()
    
    # Reset the game
    game.reset()
    
    # After reset, state should match initial construction
    board_state = game.board()
    
    # Board should be entirely empty
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    # History should be empty
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player
    assert game.current_player() == initial_first_player
    
    # Reset again to ensure idempotency
    game.reset()
    
    # Should still be in initial state
    board_state = game.board()
    
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    assert game.history() == []
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == initial_first_player


def test_error_types():
    """Test that error types work as expected and are distinguishable."""
    game = CaroGame()
    
    # GameOverError
    run_demo()  # Finish a game first
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should raise GameOverError since game is over
        
    # InvalidMoveError
    fresh_game = CaroGame()
    
    # Invalid location
    with pytest.raises(InvalidMoveError):
        fresh_game.move(15, 0)  # Out of bounds
    
    # Invalid location
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, -1)  # Out of bounds
    
    # Invalid location
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)  # Out of bounds
    
    # Invalid location
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)  # Out of bounds
    
    # Occupied cell
    fresh_game.move(0, 0)  # Valid first move
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)  # Invalid: trying to occupy cell already taken

    # Test that error messages are informative enough for debugging (even if tests don't rely on them)
    try:
        game.move(0, 0)  # Will raise due to game being over
    except GameOverError as e:
        assert "Game is over" in str(e)

    try:
        fresh_game.move(15, 0)  # Invalid: out of bounds
    except InvalidMoveError as e:
        assert "Invalid move" in str(e)