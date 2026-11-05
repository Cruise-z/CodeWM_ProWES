"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the correct positions
    board_state = final_game.board()
    
    # Check that the winning line is present
    # Expected positions for X win: (7,5) through (7,9) and (8,5) through (8,8)
    # But only (7,5) through (7,9) should be X since we're checking the final state
    for col in range(5, 10):
        assert board_state[7][col] == Player.X
    
    # Verify that (8,5) through (8,8) are O
    for col in range(5, 9):
        assert board_state[8][col] == Player.O
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game is over)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that validation precedence is properly enforced."""
    game = CaroGame()
    
    # First, make a valid move to get into play
    game.move(7, 7)
    
    # Try to make another move while game is in progress - should work
    game.move(7, 8)
    
    # Now try to make a move when game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Reset the game
    game.reset()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the canonical sequence
    moves = [
        (7, 5), (8, 5), (7, 6), (8, 6), 
        (7, 7), (8, 7), (7, 8), (8, 8), 
        (7, 9)
    ]
    
    # After first 8 moves, game should still be in progress
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        assert game.status() == Status.IN_PROGRESS
    
    # After 9th move, game should be won by X
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset correctly restores the initial game state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Store the initial state
    initial_board = game.board()
    initial_history = game.history()
    initial_status = game.status()
    initial_winner = game.winner()
    initial_current_player = game.current_player()
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is back to first player (Player.O)
    assert game.current_player() == Player.O
    
    # Verify the board size is preserved
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15