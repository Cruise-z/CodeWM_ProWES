"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules that should be tested
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all required components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify component types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_basic_functionality():
    """Test one small core rule: projectile movement and activation."""
    # Create a projectile
    projectile = Projectile(x=0.0, y=0.0, direction=45.0)
    
    # Verify initial state
    assert not projectile.is_active()
    
    # Activate the projectile
    projectile.activate()
    assert projectile.is_active()
    
    # Move the projectile
    original_x, original_y = projectile._x, projectile._y
    projectile.move(distance=1.0)
    
    # Verify movement occurred
    assert projectile._x != original_x or projectile._y != original_y
    
    # Deactivate the projectile
    projectile.deactivate()
    assert not projectile.is_active()


def test_tank_movement_and_firing():
    """Test tank movement and firing functionality."""
    # Create a tank
    tank = Tank(x=10.0, y=20.0, direction=90.0)
    
    # Store original position
    original_x, original_y = tank._x, tank._y
    
    # Move the tank
    tank.move(distance=5.0)
    
    # Verify movement occurred
    assert tank._x != original_x or tank._y != original_y
    
    # Fire the tank
    result = tank.fire()
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a collision detector
    collision = Collision()
    
    # Test with no collisions
    tank_pos = (0.0, 0.0)
    projectile_positions = [(10.0, 10.0), (20.0, 20.0)]
    
    result = collision.detect(tank_pos, projectile_positions)
    assert result is None
    
    # Test with a collision (within threshold)
    projectile_positions = [(0.5, 0.5), (10.0, 10.0)]
    result = collision.detect(tank_pos, projectile_positions)
    assert result is not None
    assert len(result) == 2
    assert result[0] == 0  # tank index
    assert result[1] in [0, 1]  # projectile index


def test_game_state_management():
    """Test basic game state management functionality."""
    # Create a state manager
    state = State()
    
    # Verify initial state
    game_data = state.get_state()
    assert game_data['score'] == 0
    assert game_data['health'] == 100
    assert game_data['level'] == 1
    assert game_data['game_over'] is False
    
    # Update state
    state.update()
    
    # Verify state was updated
    updated_data = state.get_state()
    assert updated_data['score'] == 1
    assert updated_data['health'] == 99.9
    assert updated_data['level'] == 1
    assert updated_data['game_over'] is False
    
    # Test game over condition
    state.set_state({'health': 0})
    state.update()
    assert state.is_game_over() is True


def test_main_function():
    """Test the main function from Main.py."""
    # Mock the Game class to avoid actual game execution
    with patch('tank_battle_game.game.Game') as mock_game_class:
        # Create a mock game instance
        mock_game_instance = MagicMock()
        mock_game_class.return_value = mock_game_instance
        
        # Import main function
        from Main import main
        
        # Call main
        result = main()
        
        # Verify the result
        assert result == "Game started successfully"
        
        # Verify that Game was instantiated
        mock_game_class.assert_called_once()
        
        # Verify that run was called
        mock_game_instance.run.assert_called_once()