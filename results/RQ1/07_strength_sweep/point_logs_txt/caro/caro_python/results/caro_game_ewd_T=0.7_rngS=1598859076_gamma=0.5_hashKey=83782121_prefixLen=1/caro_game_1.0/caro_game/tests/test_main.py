"""Automated tests for the Caro game main execution and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected configuration
    board_state = final_game.board()
    # Check that positions (0,0) through (0,5) are occupied by X
    for col in range(6):
        assert board_state[0][col] == Player.X
    # Check that (1,0) and (1,1) are occupied by O
    assert board_state[1][0] == Player.O
    assert board_state[1][1] == Player.O
    # Check that (0,4) is occupied by X
    assert board_state[0][4] == Player.X
    # Check that (0,5) is occupied by X (the winning move)
    assert board_state[0][5] == Player.X

    # Verify history has correct number of moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame(first_player=Player.X)
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (1, 0), (1, 1), (1, 2), (0, 5)]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now the game should be won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 6)
        
    # Try to make a move that would be invalid if game weren't over
    # This should still raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(10, 10)  # Out of bounds, but game is over


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move in an occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid - cell already occupied
    
    # Try to make a move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid - out of bounds
        
    # Try to make a move out of bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid - out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact sequence from the design
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (1, 0), (1, 1), (1, 2), (0, 5)]
    
    # Play first 8 moves - should not result in win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        # Verify each move is recorded
        assert len(game.history()) == i + 1
        
    # The ninth move should result in a win for X (horizontal)
    game.move(0, 5)  # This should create a horizontal line of 5 X's
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history now contains 9 moves
    assert len(game.history()) == 9
    # Verify the winning move was recorded
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 5
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1