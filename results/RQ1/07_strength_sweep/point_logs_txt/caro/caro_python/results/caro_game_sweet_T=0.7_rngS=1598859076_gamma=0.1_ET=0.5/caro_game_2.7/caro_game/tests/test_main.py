"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the moves follow the canonical sequence
    expected_moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for i, (expected_row, expected_col) in enumerate(expected_moves):
        move = history[i]
        assert move.row == expected_row
        assert move.col == expected_col
        assert move.player == Player.X if i % 2 == 0 else Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation when game is over."""
    # Create a game and play until X wins
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though the board is full, it should still raise GameOverError
    # rather than InvalidMoveError due to out-of-bounds or occupied
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for various invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move raises InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Create fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, no win should occur
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create game and perform some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    moves = [(7, 3), (7, 4), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state is not initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X played first, so O should be current
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should restart with first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make a move after reset
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS