"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[0][4] == Player.X  # Last move
    assert board_state[0][3] == Player.O  # Previous move
    assert board_state[0][2] == Player.X  # Previous move
    assert board_state[0][1] == Player.O  # Previous move
    assert board_state[0][0] == Player.X  # First move


def test_validation_precedence():
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = run_demo()  # This should end in X_WON after 9 moves
    
    # Attempting to make another move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that leads to a horizontal win for X."""
    # Recreate the exact sequence from Main.py
    game = CaroGame()
    
    # Sequence that should lead to horizontal win on 9th move
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - win!
    ]
    
    # Play through all moves, checking states along the way
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:  # At the 9th move (should win now)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final check: should be exactly 9 moves in history
    assert len(game.history()) == 9
    
    # Last move should be (0, 4) by X
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves to change the state
    original_game.move(0, 0)  # X
    original_game.move(1, 1)  # O
    
    # Reset the game
    original_game.reset()
    
    # After reset, state should match initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Default first player
    assert len(original_game.history()) == 0
    
    # Board should be fully empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset again to ensure idempotency
    original_game.reset()
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X