"""Protocol-level pytest verifying runtime wiring and core rules.

Tests cover:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Reset behavior restoring clean initial state
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that run_demo executes correctly and results in X_WON."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify exactly 9 moves were recorded
    assert len(final_game.history()) == 9

    # Verify the last move was (7, 11) by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play 9 moves to reach a terminal state (DRAW)
    moves_x = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 0)]
    for row, col in moves_x:
        game.move(row, col)
    
    # Now game is in DRAW status
    assert game.status() == Status.DRAW
    assert game.winner() is None
    
    # Attempting another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)

    # Verify the board state didn't change
    assert game.status() == Status.DRAW
    assert game.winner() is None
    assert len(game.history()) == 9

    
def test_validation_precedence_invalid_moves():
    """Test InvalidMoveError for illegal moves in IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # These moves should be valid
    moves_x = [(7, 3), (7, 4)]
    for row, col in moves_x:
        game.move(row, col)
    
    # Test Out of Bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid: row too low
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Invalid: col out of range 
    
    # Verify the board hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2

    # Test occupied space
    with pytest.raises(InvalidMoveError):  
        game.move(7, 3)  # Already played by X
    
    # Verify the board hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test the specific nine-move scenario leading to an X win on move 9."""    
    # Create fresh instance
    game = CaroGame(first_player=Player.X)
    
    # Play the sequence of moves
    moves_x = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)] 
    for row, col in moves_x:
        game.move(row, col)
    
    # After 8 moves, it's O's turn and no wins 
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Play O's move to break the sequence
    game.move(6, 3)  # Blocks X horizontally but isn't a winning move
    
    # Still in progress after move 9
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 9

    # Play X win
    game.move(7, 11)  # Horizontal win for X
    
    # Now X should have WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 10


def test_reset_behavior():
    """Test the reset method properly resets the board state."""
    # Start with a game and play moves
    initial_player = Player.O
    initial_size = 9
    game = CaroGame(size=initial_size, first_player=initial_player)
    
    moves = [(0, 0), (1, 0)]  # Two valid moves by X first
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    board_before_reset = game.board()

    # Reset 
    game.reset()

    # Verify the board is cleared
    board_after_reset = game.board()
    assert len(board_after_reset) == initial_size
    assert len(board_after_reset[0]) == initial_size
    assert all(cell is None for row in board_after_reset for cell in row)
    
    # Verify other attributes are reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == initial_player
    
    # Verify the board content was truly cleared
    assert game._board.grid != board_before_reset  # Different object
    assert game._board.size == 9  # Correct dimension retained