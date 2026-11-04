"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X at (7, 3)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 3


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly implemented."""
    game = CaroGame()
    
    # First, make a few valid moves to get into progress state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    
    # Try to make a move when game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Initialize a new game for next test
    game = CaroGame()
    
    # Try to make an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make an invalid move (occupied cell)
    game.move(7, 7)  # X at (7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place O at same position


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in horizontal win on ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Execute first 8 moves - no win expected
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        # Verify current player has switched properly
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.O
        else:  # O's turn
            assert game.current_player() == Player.X
        # Verify move history increased
        assert len(game.history()) == i + 1
    
    # Now make the 9th move which should result in win
    game.move(7, 3)  # X at (7, 3) - should create 5 in a row horizontally
    
    # Verify game state after win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify final move was recorded
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 3


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start with demo sequence
    game = run_demo()
    
    # Verify we're in a win state
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Verify game is now back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check that board is empty (all cells should be None)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Now try making a move to verify game is playable again
    game.move(7, 7)  # X at (7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1
    
    # Verify history contains correct Move object
    move = game.history()[0]
    assert isinstance(move, Move)
    assert move.player == Player.X
    assert move.row == 7
    assert move.col == 7