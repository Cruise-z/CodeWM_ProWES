"""Test suite for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and demonstrates a horizontal win."""
    # Run the demo to verify the canonical sequence works
    result = run_demo()
    
    # Since run_demo doesn't return anything, we just ensure it executes without error
    assert result is None


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until game ends (should be a win for X)
    moves = [
        (0, 0),  # Player X
        (1, 0),  # Player O
        (0, 1),  # Player X
        (1, 1),  # Player O
        (0, 2),  # Player X
        (1, 2),  # Player O
        (0, 3),  # Player X
        (1, 3),  # Player O
        (0, 4),  # Player X - wins!
    ]
    
    for row, col in moves[:-1]:  # Play all but last move
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_moves_during_game() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row (15 is invalid for 15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col (15 is invalid for 15x15 board)
    
    # Test occupied position move  
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Position already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence:
    moves = [
        (0, 0),  # Player X
        (1, 0),  # Player O
        (0, 1),  # Player X
        (1, 1),  # Player O
        (0, 2),  # Player X
        (1, 2),  # Player O
        (0, 3),  # Player X
        (1, 3),  # Player O
        (0, 4),  # Player X - wins!
    ]

    # Play first 8 moves, check that game is still in progress
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        if i < 7:  # After first 7 moves, still in progress
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
    
    # Play the 9th move which should result in a win for X
    game.move(0, 4)  
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to get into a non-initial state
    moves = [
        (0, 0),
        (1, 0),
        (0, 1),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify that everything is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_final_status_printed_by_demo() -> None:
    """Test that the demo prints the expected final status after the canonical sequence."""
    # Import sys to capture stdout
    import io
    import sys
    
    # Capture stdout
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        run_demo()
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON"
    finally:
        # Reset stdout
        sys.stdout = sys.__stdout__