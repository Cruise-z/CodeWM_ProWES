"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move in history is (7, 11) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WIN
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Out of bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move to occupy (7, 7)
    game.move(7, 7)
    
    # Trying to move to the same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Define the canonical moves leading to horizontal win
    moves = [
        (7, 7),  # X first move
        (8, 7),  # O first move
        (7, 8),  # X second move  
        (8, 8),  # O second move
        (7, 9),  # X third move
        (8, 9),  # O third move
        (7, 10), # X fourth move
        (8, 10), # O fourth move
        (7, 11)  # X fifth move (winning move) 
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:-1]):  
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play final move that causes win
    game.move(*moves[-1])
    
    # Should now be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to pristine initial state.""" 
    game = run_demo()  # Start with a game that ended with X_WIN
    
    # Reset the game 
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be playable again from clean state
    game.move(7, 7)  # Should succeed
    assert game.status() == Status.IN_PROGRESS