"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame()
    
    # Play the canonical sequence to get X win on move 9
    moves = [
        (0, 0), (0, 5), (0, 1), (0, 6), (0, 2), 
        (0, 7), (0, 3), (0, 8), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Make a valid move to put a stone
    game.move(0, 0)
    
    # Try to make a move on an already occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X on the ninth move."""
    game = CaroGame()
    
    # The sequence for horizontal win:
    # Moves 1-5: X at (0,0), (0,1), (0,2), (0,3), (0,4) 
    # Moves 6-9: O at (0,5), X at (0,6), (0,7), (0,8)
    # So move 9 should result in a win for X
    moves = [
        (0, 0), (0, 5), (0, 1), (0, 6), (0, 2), 
        (0, 7), (0, 3), (0, 8), (0, 4)
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Now play the 9th move (should win for X)
    game.move(0, 4)
    
    # Verify game has ended with X as winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game to some state
    game = CaroGame()
    
    # Play some moves
    moves = [
        (0, 0), (0, 5), (0, 1), (0, 6), (0, 2), 
        (0, 7), (0, 3), (0, 8), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is in a non-initial state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None