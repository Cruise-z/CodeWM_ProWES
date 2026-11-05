"""Test suite for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows a horizontal win for X
    board = final_game.board()
    expected_row = 7
    for col in range(3, 8):  # cols 3 to 7 inclusive
        assert board[expected_row][col] == Player.X
    
    # Verify the last move was indeed X at (7, 7)
    history = final_game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 7


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First make some moves to get into progress state
    game.move(7, 3)
    game.move(7, 2)
    game.move(7, 4)
    
    # Now try to make a move when game is already over (should fail with GameOverError)
    # But we haven't won yet, so this shouldn't trigger yet
    
    # Complete the win condition for X
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)  # This makes X win horizontally
    
    # Now game is in progress but actually won, so any further moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_moves_out_of_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds moves in an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board limits (15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board limits (15x15 board)


def test_invalid_moves_occupied() -> None:
    """Test InvalidMoveError for occupied cell moves in an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Occupy a spot
    game.move(7, 3)
    
    # Try to make a move on that occupied spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the sequence step by step
    moves = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 8),  # O
        (7, 5),  # X
        (7, 9),  # O
        (7, 6),  # X
        (7, 10), # O
        (7, 7),  # X - should win
    ]
    
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        # Verify that game is not won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Last move should result in win
    last_move = moves[-1]
    game.move(*last_move)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the position counts as part of the five consecutive
    board = game.board()
    for col in range(3, 8):
        assert board[7][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    # Play a few moves
    original_game.move(7, 3)
    original_game.move(7, 4)
    
    # Now reset the game
    original_game.reset()
    
    # Verify the board is clear
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify the history is cleared
    assert len(original_game.history()) == 0
    
    # Verify the status is back to IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify the winner is None
    assert original_game.winner() is None
    
    # Verify the current player is the first player (which is O)
    assert original_game.current_player() == Player.O
    
    # Verify that a subsequent move is valid
    original_game.move(7, 7)
    assert original_game.board()[7][7] == Player.O