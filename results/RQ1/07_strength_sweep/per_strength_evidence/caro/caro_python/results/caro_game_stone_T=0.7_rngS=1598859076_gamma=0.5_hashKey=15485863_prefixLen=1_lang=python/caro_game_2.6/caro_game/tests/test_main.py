"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    # Verify the last move was at (7, 9) by Player X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 9
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a game that ends with X win
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    # Out of bounds move
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    # Occupied cell move
    new_game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 5),  # X plays at row 7, col 5
        (7, 4),  # O plays at row 7, col 4
        (7, 6),  # X plays at row 7, col 6
        (7, 3),  # O plays at row 7, col 3
        (7, 7),  # X plays at row 7, col 7
        (7, 2),  # O plays at row 7, col 2
        (7, 8),  # X plays at row 7, col 8
        (7, 1),  # O plays at row 7, col 1
        (7, 9),  # X plays at row 7, col 9 - wins!
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should contain i+1 moves
        assert len(game.history()) == i + 1
    
    # Play last move, expecting X win
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move details
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 9
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 7)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset again to ensure idempotency
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0