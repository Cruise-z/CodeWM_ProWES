"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and produces expected results."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Verify the game has the correct status (X_WON)
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify that the last move in history was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify that the last move was at the correct position
    assert final_game.history()[-1].row == 7
    assert final_game.history()[-1].col == 10
    
    # Verify board reflects the completed game
    board_state = final_game.board()
    assert board_state[7][10] == Player.X
    
    # Verify game cannot be continued after winning
    with pytest.raises(GameOverError):
        final_game.move(0, 0)


def test_validation_precedence() -> None:
    """Test that validation order is properly enforced."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Make a move to put a stone in the center
    game.move(7, 7)
    
    # Attempt a move outside bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Attempt a move on an occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Make another valid move so we're in a position to check GameOverError
    game.move(7, 6)
    
    # Make another valid move so we're in a position to check GameOverError
    game.move(7, 5)
    
    # After a win condition is met (for demonstration), the next attempt
    # to make a move should raise GameOverError because status is no longer IN_PROGRESS
    # However, in our case, since we're testing validation order,
    # this will not be reached due to earlier checks. Let's just validate the current game
    # state matches expectations.
    assert game.status() == Status.IN_PROGRESS
    
    # Now let’s trigger the win state
    game.move(7, 8)
    game.move(7, 4)
    game.move(7, 9)
    game.move(7, 3)
    game.move(7, 10)  # This should cause X_WIN

    # Once game is over, all further moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 2)
        

def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move horizontal win sequence."""
    # Run the demo to get the final game state
    final_game = run_demo()
    
    # Check that we indeed won with X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check the history has correct number of moves and correct players
    hist = final_game.history()
    assert len(hist) == 9
    
    # Check that odd-numbered moves (1st, 3rd, etc.) were made by X
    for i in range(0, 9, 2):
        assert hist[i].player == Player.X
    
    # Check that even-numbered moves (2nd, 4th, etc.) were made by O
    for i in range(1, 9, 2):
        assert hist[i].player == Player.O
    
    # Check the specific sequence to make sure it's the intended one
    expected_moves = [
        (7, 6),  # X first
        (7, 5),  # O second
        (7, 7),  # X third
        (7, 4),  # O fourth
        (7, 8),  # X fifth
        (7, 3),  # O sixth
        (7, 9),  # X seventh
        (7, 2),  # O eighth
        (7, 10),  # X ninth - win condition
    ]
    actual_moves = [(move.row, move.col) for move in hist]
    
    assert actual_moves == expected_moves
  

def test_reset_behavior() -> None:
    """Verify that reset behaves correctly and restores initial conditions."""
    # Run the demo to get a fully processed game
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check board is clear
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Check history is clear
    assert len(final_game.history()) == 0
    
    # Check winner is None
    assert final_game.winner() is None
    
    # Check status is IN_PROGRESS
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check current player is back to first player (Player.X)
    assert final_game.current_player() == Player.X
    
    # Check that we can now make moves again
    final_game.move(7, 7)
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.current_player() == Player.O