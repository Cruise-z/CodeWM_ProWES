"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player.X at (7, 11)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates a game ending in X_WIN
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail - already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves leading to horizontal win on ninth move (7,11)
    moves = [
        (7, 7),  # X - 1st
        (7, 6),  # O - 2nd
        (7, 8),  # X - 3rd
        (7, 5),  # O - 4th
        (7, 9),  # X - 5th
        (7, 4),  # O - 6th
        (7, 10), # X - 7th
        (7, 3),  # O - 8th
        (7, 11)  # X - 9th, win
    ]
    
    # Play first 8 moves, expect IN_PROGRESS
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.current_player() == Player.O if i % 2 == 0 else Player.X
    
    # Play ninth move - this should result in X win  
    game.move(*moves[8])
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset cleans the board and restores initial state.""" 
    game = run_demo()  # Start with a completed game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Should have no winner
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X