"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was at (7, 8) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves (no win yet)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
        
    # Make the ninth move that causes a win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should have exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify move history contents
    expected_moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
                      (7, 5), (7, 6), (7, 7), (7, 8)]
    actual_moves = [(move.row, move.col) for move in game.history()]
    assert actual_moves == expected_moves


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with canonical demo sequence
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(original_game.history()) == 0
    
    # Winner should be None
    assert original_game.winner() is None
    
    # Status should be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert original_game.current_player() == Player.X
    
    # Game should be playable again
    original_game.move(7, 7)
    assert len(original_game.history()) == 1
    assert original_game.status() == Status.IN_PROGRESS