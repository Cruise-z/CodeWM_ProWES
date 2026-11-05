"""Automated tests for the Caro game main runtime and core rules."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that Main.py's demo runs correctly and ends with X_WIN."""
    # Run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify each move in history
    expected_moves = [
        (7, 6, Player.X),
        (7, 7, Player.O),
        (7, 5, Player.X),
        (7, 8, Player.O),
        (7, 4, Player.X),
        (7, 9, Player.O),
        (7, 3, Player.X),
        (7, 10, Player.O),
        (7, 2, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == player


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a win state
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Now X should win
    game.move(7, 3)  # X wins here
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)

    # Even if the move would be valid otherwise, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for various invalid cases."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # X places at (7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to place at same spot

    
def test_reset_behavior():
    """Test that reset() restores the game to initial clean state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 6), (7, 7), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify board is clean
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Verify history cleared
    assert len(game.history()) == 0
    
    # Verify game state restored
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None