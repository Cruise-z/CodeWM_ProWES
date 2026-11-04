"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design document.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that the game object contains the expected components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the components are of the correct type
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """Test the collision detection logic with a simple case."""
    collision = Collision()
    
    # Test case where collision occurs (distance < tolerance)
    result = collision.detect(0.0, 0.0, 0.5, 0.5, tolerance=1.0)
    assert result is True
    
    # Test case where no collision occurs (distance > tolerance)
    result = collision.detect(0.0, 0.0, 2.0, 2.0, tolerance=1.0)
    assert result is None
    
    # Test case where collision occurs at exact tolerance
    result = collision.detect(0.0, 0.0, 1.0, 0.0, tolerance=1.0)
    assert result is True


def test_core_rule_state_updates():
    """Test the game state update logic with a simple case."""
    state = State()
    
    # Verify initial state
    initial_data = state.get_data()
    assert initial_data['score'] == 0
    assert initial_data['health'] == 100
    assert initial_data['level'] == 1
    assert initial_data['game_over'] is False
    assert initial_data['winner'] is None
    
    # Test projectile hit event
    state.update(event='projectile_hit')
    updated_data = state.get_data()
    assert updated_data['score'] == 10
    
    # Test tank destroyed event
    state.update(event='tank_destroyed')
    updated_data = state.get_data()
    assert updated_data['health'] == 75
    assert updated_data['game_over'] is False  # Not yet game over
    
    # Test game over condition
    state.update(event='tank_destroyed')  # Health drops to 50
    state.update(event='tank_destroyed')  # Health drops to 25
    state.update(event='tank_destroyed')  # Health drops to 0, game over
    updated_data = state.get_data()
    assert updated_data['health'] == 0
    assert updated_data['game_over'] is True
    assert updated_data['winner'] == 'enemy'
    
    # Test resetting the state
    state.reset()
    reset_data = state.get_data()
    assert reset_data['score'] == 0
    assert reset_data['health'] == 100
    assert reset_data['level'] == 1
    assert reset_data['game_over'] is False
    assert reset_data['winner'] is None


def test_tank_movement():
    """Test tank movement functionality."""
    tank = Tank(x=1.0, y=1.0, direction=45.0)
    
    # Store original values
    original_x = tank._x
    original_y = tank._y
    
    # Move the tank
    tank.move(distance=2.0)
    
    # Verify movement occurred
    assert tank._x == original_x + 2.0 * 0.1
    assert tank._y == original_y + 2.0 * 0.1


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(x=1.0, y=1.0, direction=90.0)
    
    # Store original values
    original_x = projectile._x
    original_y = projectile._y
    
    # Move the projectile
    projectile.move(distance=3.0)
    
    # Verify movement occurred
    assert projectile._x == original_x + 3.0 * 0.2
    assert projectile._y == original_y + 3.0 * 0.2


def test_game_run_method():
    """Test that the game run method executes without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"