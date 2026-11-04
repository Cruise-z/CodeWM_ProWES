"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all the core components can be imported
    and that the Game class can be instantiated and run successfully.
    """
    # Create an instance of the Game class
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run (no exceptions should occur)
    # Note: This test doesn't actually run the full game loop,
    # but rather ensures the method exists and can be called
    try:
        # We're not actually calling game.run() here because it would
        # enter an infinite loop. Instead, we verify the method exists
        # and is callable.
        assert callable(getattr(game, 'run'))
    except AttributeError:
        assert False, "Game.run() method does not exist"


def test_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    with simple test cases.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (5, 0) - within collision range
    projectile = Projectile(position=(5.0, 0.0))
    
    # Create a collision detector
    collision = Collision()
    
    # Test collision detection when objects are close enough
    result = collision.detect(tank, projectile)
    assert result is True, "Tank and projectile should collide when distance < collision radius"
    
    # Create a projectile at position (15, 0) - outside collision range
    projectile_far = Projectile(position=(15.0, 0.0))
    
    # Test collision detection when objects are too far apart
    result = collision.detect(tank, projectile_far)
    assert result is False, "Tank and projectile should not collide when distance > collision radius"
    
    # Test collision detection with objects exactly at collision boundary
    projectile_boundary = Projectile(position=(10.0, 0.0))
    result = collision.detect(tank, projectile_boundary)
    assert result is True, "Tank and projectile should collide when distance = collision radius"


def test_game_state_update():
    """
    Test the basic functionality of game state updates.
    
    This test verifies that the state management works correctly
    with simple operations.
    """
    # Create a state manager
    state = State()
    
    # Verify initial state
    initial_data = state.game_data
    assert initial_data["score"] == 0
    assert initial_data["round_number"] == 1
    assert initial_data["game_over"] is False
    assert initial_data["winner"] is None
    
    # Update the state
    state.update()
    
    # Verify updated state
    updated_data = state.game_data
    assert updated_data["score"] == 10  # Should have increased by 10
    assert updated_data["round_number"] == 1  # Should remain unchanged
    assert updated_data["game_over"] is False  # Should remain false
    assert updated_data["winner"] is None  # Should remain None
    
    # Reset the state
    state.reset()
    
    # Verify reset state
    reset_data = state.game_data
    assert reset_data["score"] == 0
    assert reset_data["round_number"] == 1
    assert reset_data["game_over"] is False
    assert reset_data["winner"] is None


def test_tank_movement():
    """
    Test basic tank movement functionality.
    
    This test verifies that the tank can be created and has expected properties.
    """
    # Create a tank with default position and direction
    tank = Tank()
    
    # Verify default properties
    assert tank.position == (0.0, 0.0)
    assert tank.direction == 0.0
    
    # Create a tank with custom position and direction
    custom_tank = Tank(position=(10.0, 20.0), direction=45.0)
    
    # Verify custom properties
    assert custom_tank.position == (10.0, 20.0)
    assert custom_tank.direction == 45.0


def test_projectile_movement():
    """
    Test basic projectile movement functionality.
    
    This test verifies that the projectile can be created and has expected properties.
    """
    # Create a projectile with default position and velocity
    projectile = Projectile()
    
    # Verify default properties
    assert projectile.position == (0.0, 0.0)
    assert projectile.velocity == (0.0, 0.0)
    
    # Create a projectile with custom position and velocity
    custom_projectile = Projectile(position=(5.0, 10.0), velocity=(1.0, 2.0))
    
    # Verify custom properties
    assert custom_projectile.position == (5.0, 10.0)
    assert custom_projectile.velocity == (1.0, 2.0)