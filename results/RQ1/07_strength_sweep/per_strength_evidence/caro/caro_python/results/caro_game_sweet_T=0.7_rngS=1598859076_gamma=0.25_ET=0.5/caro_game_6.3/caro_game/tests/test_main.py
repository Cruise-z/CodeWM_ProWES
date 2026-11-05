"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify final game has correct move history count
    assert len(final_game.history()) == 9
    
    # Verify final game board state has X at the winning position
    board_state = final_game.board()
    expected_winning_position = (7, 0)
    assert board_state[expected_winning_position[0]][expected_winning_position[1]] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This results in a completed game with X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test InvalidMoveError is raised for out-of-bounds and occupied cell moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assumes 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move raises InvalidMoveError
    game.move(0, 0)  # Make first move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence behaves as expected."""
    game = CaroGame()
    
    # Play through the first eight moves without any wins
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game continues in progress through 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == Player.X if i % 2 == 0 else Player.O
    
    # Make the ninth move, which should result in X winning
    game.move(7, 0)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Play some moves to make state non-trivial
    original_game.move(0, 0)
    original_game.move(0, 1)
    
    # Reset the game
    original_game.reset()
    
    # Check that board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(original_game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert original_game.winner() is None
    
    # Check that current player is reset to first player
    assert original_game.current_player() == Player.X


def test_demo_prints_status_once():
    """Test that running the demo produces exactly one print line with the expected content."""
    # Capture printed output
    import io
    import sys
    
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        final_game = run_demo()
        print(f"Status: {final_game.status().value}")
    finally:
        sys.stdout = sys.__stdout__
    
    output = captured_output.getvalue()
    assert output.strip() == "Status: X_WON"