"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game is in the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 1


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    moves = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # The game should now be in progress, let's make one more move to win
    game.move(7, 8)  # This should result in X winning
    
    # Assert that game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Test InvalidMoveError for out-of-bounds move when game is over
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_invalid_move_errors_during_gameplay():
    """Test that InvalidMoveError is raised appropriately during gameplay."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 5)
    
    # Try to make the same move again - should fail with InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)
    
    # Try to make move outside of bounds - should fail with InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 5)
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 20)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # The exact sequence from Main.py that leads to a win on the ninth move
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 4),  # X third move
        (7, 7),  # O fourth move
        (7, 3),  # X fifth move
        (7, 8),  # O sixth move
        (7, 2),  # X seventh move
        (7, 9),  # O eighth move
        (7, 1),  # X ninth move - wins horizontally
    ]
    
    # Play through all moves except the last one
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Play the final move that causes the win
    game.move(7, 1)
    
    # Should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Last move should be at (7, 1) by Player.X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 1


def test_reset_behavior():
    """Test that reset properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]