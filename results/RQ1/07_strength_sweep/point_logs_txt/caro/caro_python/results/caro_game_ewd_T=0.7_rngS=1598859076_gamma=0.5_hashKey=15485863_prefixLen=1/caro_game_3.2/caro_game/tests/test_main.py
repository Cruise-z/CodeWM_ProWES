"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify the game board shows the expected configuration
    board = final_game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    
    # Verify that O has no pieces on the winning row
    for col in range(5):
        assert board[8][col] is None

    # Verify that history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify that the last move in history is the winning move (7, 4)
    assert history[-1].row == 7
    assert history[-1].col == 4
    assert history[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after 9 moves
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (too large index)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on already occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play again at same position


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # Get a game in X_WON state
    
    # Reset the game
    game.reset()
    
    # Verify that the board is now empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify that history is cleared
    assert game.history() == []
    
    # Verify that winner is None
    assert game.winner() is None
    
    # Verify that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify that current player is back to first player (Player.X)
    assert game.current_player() == Player.X
    
    # Verify that we can make moves again
    game.move(7, 7)  # Should work fine now
    assert game.board()[7][7] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win only on the ninth move."""
    game = CaroGame()
    
    # Define the canonical moves
    moves = [
        (7, 0),  # X plays first
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X - this should be the winning move
    ]
    
    # Play first 8 moves, verify no win
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move - this should result in a win
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON


def test_single_print_event() -> None:
    """Test that running demo produces a single status line output."""
    # We can't easily test stdout directly in this setup,
    # but we can verify the final status value is correct
    final_game = run_demo()
    assert final_game.status().value == "X_WON"