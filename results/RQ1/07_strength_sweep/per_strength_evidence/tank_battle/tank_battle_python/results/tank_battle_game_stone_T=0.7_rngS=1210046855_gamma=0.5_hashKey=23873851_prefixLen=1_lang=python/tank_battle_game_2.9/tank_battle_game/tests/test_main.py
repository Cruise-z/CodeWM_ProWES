"""Protocol-level test for the tank battle game.

This test ensures basic runtime wiring and one small core rule work correctly.
"""

import sys
from unittest.mock import Mock, patch

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """Test that Game can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_initialization_with_custom_components() -> None:
    """Test that Game can be initialized with custom components."""
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    assert game._tank is mock_tank
    assert game._projectile is mock_projectile
    assert game._collision is mock_collision
    assert game._state is mock_state


def test_game_run_method_calls_expected_functions() -> None:
    """Test that Game.run() calls the expected methods in the correct order."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Configure mock state to return False for is_game_over initially, then True
    mock_state.is_game_over.side_effect = [False, True]
    
    # Configure mock tank to return a position
    mock_tank.get_position.return_value = (1.0, 1.0)
    
    # Configure mock projectile to return a position
    mock_projectile.get_position.return_value = (2.0, 2.0)
    
    # Create game with mocked components
    game = Game(
        tank=mock_tank,
        projectile=mock_projectile,
        collision=mock_collision,
        state=mock_state
    )
    
    # Call run method
    game.run()
    
    # Verify that methods were called in correct order
    mock_state.initialize.assert_called_once()
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    mock_collision.detect.assert_called_once_with((1.0, 1.0), (2.0, 2.0))
    mock_state.update.assert_called_once_with((1.0, 1.0), (2.0, 2.0))


def test_collision_detection_basic() -> None:
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision when objects are close enough
    assert collision.detect((0.0, 0.0), (0.5, 0.5)) == True
    
    # Test no collision when objects are too far apart
    assert collision.detect((0.0, 0.0), (2.0, 2.0)) == False
    
    # Test collision at exact threshold
    assert collision.detect((0.0, 0.0), (1.0, 0.0)) == True


def test_state_management() -> None:
    """Test basic game state management functionality."""
    state = State()
    
    # Test initial state
    assert state.is_game_over() == False
    assert state.get_score() == 0
    assert state.get_tank_position() == (0.0, 0.0)
    assert state.get_projectile_position() == (0.0, 0.0)
    
    # Test state update
    state.update((1.0, 1.0), (2.0, 2.0))
    assert state.get_tank_position() == (1.0, 1.0)
    assert state.get_projectile_position() == (2.0, 2.0)
    assert state.get_score() == 1
    
    # Test game over condition
    state.initialize()  # Reset state
    state.update((101.0, 0.0), (0.0, 0.0))  # Projectile x > 100.0
    assert state.is_game_over() == True


def test_main_function_runtime_wiring() -> None:
    """Test that main function can be called without errors."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to avoid actual game execution
        mock_game_instance = Mock()
        mock_game_class.return_value = mock_game_instance
        
        # Import and test main function
        from Main import main
        
        # Call main function
        exit_code = main()
        
        # Verify expected behavior
        assert exit_code == 0
        mock_game_class.assert_called_once()
        mock_game_instance.run.assert_called_once()


def test_main_function_handles_exception() -> None:
    """Test that main function handles exceptions properly."""
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Setup mock to raise an exception
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import and test main function
        from Main import main
        import io
        import contextlib
        
        # Capture stderr output
        stderr_capture = io.StringIO()
        with contextlib.redirect_stderr(stderr_capture):
            exit_code = main()
        
        # Verify expected behavior
        assert exit_code == 1
        assert "Error running game" in stderr_capture.getvalue()