"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves in history are correct
    expected_moves = [
        Move(7, 6, Player.X),
        Move(6, 6, Player.O),
        Move(7, 7, Player.X),
        Move(6, 7, Player.O),
        Move(7, 8, Player.X),
        Move(6, 8, Player.O),
        Move(7, 9, Player.X),
        Move(6, 9, Player.O),
        Move(7, 10, Player.X),
    ]
    
    assert final_game.history() == expected_moves
    
    # Verify current player is X (since last move was by X and game ended)
    assert final_game.current_player() == Player.X
    
    # Verify winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation checks happen in correct order."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # First move should succeed
    game.move(7, 7)
    
    # Attempting another move on the same spot should fail with InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Attempting move outside bounds should fail with InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
    
    # Finish the game by making moves that don't create a win
    moves = [(6, 6), (6, 7), (6, 8), (6, 9), (6, 10), (6, 11), (6, 12), (6, 13)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in DRAW status
    assert game.status() == Status.DRAW
    
    # Trying to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move sequence that results in X winning."""
    # Setup the game as in canonical sequence
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one and verify no win until the last one
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Check that no win occurs before the 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make the 9th move which should cause X to win
    game.move(7, 10)
    
    # Verify game state after win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify board reflects the win
    board_state = game.board()
    # Check that the winning line is indeed filled by X
    for i in range(6, 11):  # Columns 6 through 10
        assert board_state[7][i] == Player.X


def test_reset_behavior() -> None:
    """Test that resetting the game restores clean initial state."""
    # Run the demo to get a completed game
    final_game = run_demo()
    
    # Reset the game
    final_game.reset()
    
    # Verify board is empty
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert len(final_game.history()) == 0
    
    # Verify game status is IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert final_game.winner() is None
    
    # Verify current player is back to first player (X)
    assert final_game.current_player() == Player.X
    
    # Verify board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15