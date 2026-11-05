"""Automated tests for the Caro game runtime and core rules.

This module verifies the correct behavior of the Caro game implementation
including runtime wiring, validation precedence, canonical nine-move win,
and reset behavior.
"""

import pytest
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Verify runtime wiring by running the demo and checking final state."""
    final_game = run_demo()
    
    # Check that the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Check that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Check that the last move was indeed at (7, 8)
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X
    
    # Check that winner is correctly set
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverError():
    """Verify GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to get to a win state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X won)
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # History should remain unchanged
    assert len(game.history()) == 9


def test_validation_precedenceInvalidMoveError_bounds():
    """Verify InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedenceInvalidMoveError_occupied():
    """Verify InvalidMoveError for occupied cell on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 0)
    assert len(game.history()) == 1
    
    # Try to make move on same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # Make eight moves (no win yet)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that game continues to be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        # Check that current player alternated appropriately
        if i % 2 == 0:
            assert game.current_player() == Player.O
        else:
            assert game.current_player() == Player.X
    
    # Make final move that causes win
    game.move(7, 8)
    # Check that game ended with X winning
    assert game.status() == Status.X_WON
    # Check that history has 9 elements
    assert len(game.history()) == 9
    # Check that winner is X
    assert game.winner() == Player.X
    
    # Check final move was correct
    final_move = game.history()[-1]
    assert isinstance(final_move, Move)
    assert final_move.row == 7
    assert final_move.col == 8
    assert final_move.player == Player.X


def test_reset_behavior():
    """Verify reset behavior returns game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to put game in a non-initial state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Check that game now has moves and isn't in initial state
    assert len(game.history()) == 5
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # X moved first, so O is next
    
    # Reset game
    game.reset()
    
    # Check that game returned to initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Check board is empty
    board_state = game.board()
    for i in range(len(board_state)):
        for j in range(len(board_state[i])):
            assert board_state[i][j] is None