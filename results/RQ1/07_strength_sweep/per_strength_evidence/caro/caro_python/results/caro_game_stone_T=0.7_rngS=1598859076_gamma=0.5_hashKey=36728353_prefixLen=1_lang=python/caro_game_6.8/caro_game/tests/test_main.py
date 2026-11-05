""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. Runtime wiring: import and execution of the demo
2. Core rule behaviors: validation precedence, win detection, reset
3. Error handling: appropriate exceptions for illegal moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the demo runs and ends with X_WON status after nine moves."""
    # Run the demo to get the final state
    result_status = run_demo()
    
    # Verify that the demo results in an X win
    assert result_status == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised immediately if trying to move when game is not in progress."""
    game = CaroGame()
    
    # First, finish the game with a win
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
        (7, 4), (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify the game is indeed won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError is correctly raised for various invalid scenarios in IN_PROGRESS games."""
    game = CaroGame()
    
    # Test move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on an occupied cell
    game.move(7, 7)  # First move is valid
    assert game.status() == Status.IN_PROGRESS  # Game in progress after valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell again should fail


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the precise canonical nine-move winning sequence."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6),
        (7, 7), 
        (7, 8),
        (7, 9), 
        (7, 5),
        (7, 4),
        (7, 3), 
        (7, 2),
        (7, 1)
    ]
    
    # Play the sequence
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
    
        if i < 9:
            # All moves before ninth should keep the game in progress
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # After ninth move, it should be a win for X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    original_first_player = Player.O
    game = CaroGame(first_player=original_first_player)
    
    moves_to_play = [
        (7, 6),
        (7, 7), 
        (7, 8),
        (7, 9), 
        (7, 5),
        (7, 4),
        (7, 3), 
        (7, 2)
    ]
    
    for row, col in moves_to_play:
        game.move(row, col)
    
    initial_history_length = len(game.history())
    
    # Now reset the game
    game.reset()  # Reset should clear board and state
    
    # After reset, state variables should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []
    
    expected_initial_current_player = game._first_player
    assert game.current_player() == expected_initial_current_player

    board_matrix = game.board()
    for row in board_matrix:
        for cell in row:
            assert cell is None  # All should be empty