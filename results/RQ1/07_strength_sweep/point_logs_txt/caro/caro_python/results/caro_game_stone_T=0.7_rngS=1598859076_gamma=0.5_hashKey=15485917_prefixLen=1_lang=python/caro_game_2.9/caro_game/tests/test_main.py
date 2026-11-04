"""Automated tests for the Caro game runtime and core behavior."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move was made by Player X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a move to put it in progress
    game2 = CaroGame()
    game2.move(7, 0)  # Should succeed
    
    # Now try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
        
    # Try to move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(7, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Sequence that leads to X winning on the 9th move
    moves = [
        (7, 0),  # Player X
        (6, 0),  # Player O
        (7, 1),  # Player X
        (6, 1),  # Player O
        (7, 2),  # Player X
        (6, 2),  # Player O
        (7, 3),  # Player X
        (6, 3),  # Player O
        (7, 4),  # Player X - this move wins for X
    ]
    
    # Play through the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move that should win for X
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Final history should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = run_demo()  # End with a win
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Game state should be reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player