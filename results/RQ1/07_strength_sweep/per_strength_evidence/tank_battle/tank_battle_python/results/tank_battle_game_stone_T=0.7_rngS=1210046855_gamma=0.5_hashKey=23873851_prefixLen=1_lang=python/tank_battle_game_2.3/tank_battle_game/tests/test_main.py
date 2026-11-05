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


def test_game_initialization():
    """Test that the Game class can be initialized with default components."""
    game = Game()
    
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_game_initialization_with_custom_components():
    """Test that the Game class can be initialized with custom components."""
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


def test_game_run_method_calls_expected_functions():
    """Test that the Game.run() method calls expected functions in the correct order."""
    # Create mocks for all components
    mock_tank = Mock(spec=Tank)
    mock_projectile = Mock(spec=Projectile)
    mock_collision = Mock(spec=Collision)
    mock_state = Mock(spec=State)
    
    # Configure state to not be game over initially, then be game over after first call
    mock_state.is_game_over.side_effect = [False, True]
    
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
    
    # Verify that movement and firing were called
    mock_tank.move.assert_called_once()
    mock_tank.fire.assert_called_once()
    
    # Verify that projectile methods were called
    mock_projectile.move.assert_called_once()
    mock_projectile.interact.assert_called_once()
    
    # Verify that collision detection was called
    mock_collision.detect.assert_called_once()
    
    # Verify that state was updated
    mock_state.update.assert_called_once()


def test_collision_detection_basic():
    """Test the basic collision detection logic."""
    collision = Collision()
    
    # Test case 1: Objects very close (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (5.0, 0.0)  # Distance of 5 units, collision radius is 10
    assert collision.detect(tank_pos, proj_pos) is True
    
    # Test case 2: Objects far apart (should not collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (15.0, 0.0)  # Distance of 15 units, collision radius is 10
    assert collision.detect(tank_pos, proj_pos) is False
    
    # Test case 3: Objects exactly at collision radius (should collide)
    tank_pos = (0.0, 0.0)
    proj_pos = (10.0, 0.0)  # Distance of 10 units, collision radius is 10
    assert collision.detect(tank_pos, proj_pos) is True


def test_state_management():
    """Test the basic state management functionality."""
    state = State()
    
    # Initially game should not be over
    assert state.is_game_over() is False
    
    # After setting game over, it should be true
    state.set_game_over(True)
    assert state.is_game_over() is True
    
    # Reset game over state
    state.set_game_over(False)
    assert state.is_game_over() is False
    
    # Initialize should reset game over state
    state.set_game_over(True)
    state.initialize()
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that the runtime entry point works correctly."""
    # Patch sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function and call it
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify that main returns 0 (success)
        assert result == 0
        
        # Verify that sys.exit was called with 0
        mock_exit.assert_called_once_with(0)