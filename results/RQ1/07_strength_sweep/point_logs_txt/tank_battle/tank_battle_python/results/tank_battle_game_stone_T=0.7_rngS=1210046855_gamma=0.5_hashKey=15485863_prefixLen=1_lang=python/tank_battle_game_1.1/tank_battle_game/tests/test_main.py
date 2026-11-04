"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_collision_detection_basic():
    """
    Test the basic collision detection functionality.
    
    This verifies one small core rule: collision detection between tank and projectile.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (0.3, 0.4) - within tolerance
    projectile = Projectile(position=(0.3, 0.4))
    
    # Create collision detector with default tolerance
    collision = Collision()
    
    # Check for collision - should be True since distance is 0.5 which equals tolerance
    result = collision.detect(tank, projectile)
    assert result is True


def test_collision_detection_no_collision():
    """
    Test collision detection when objects are far apart.
    
    This ensures the collision detection works correctly when no collision occurs.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (1.0, 1.0) - outside tolerance
    projectile = Projectile(position=(1.0, 1.0))
    
    # Create collision detector with default tolerance
    collision = Collision()
    
    # Check for collision - should be False since distance is sqrt(2) > 0.5
    result = collision.detect(tank, projectile)
    assert result is False


def test_state_update_on_collision():
    """
    Test that game state updates correctly when a collision is detected.
    
    This verifies the core rule for game state management.
    """
    # Create state manager
    state = State()
    
    # Initially game should not be over and score should be 0
    assert state.game_over is False
    assert state.score == 0
    
    # Update state with collision detected
    state.update(True)
    
    # After collision, game should be over and score should be 100
    assert state.game_over is True
    assert state.score == 100


def test_tank_movement():
    """
    Test that tank movement works correctly.
    
    This verifies the tank movement logic.
    """
    # Create tank at origin
    tank = Tank(position=(0.0, 0.0))
    
    # Store initial position
    initial_position = tank.position
    
    # Move tank
    tank.move(distance=2.0)
    
    # Check that position has changed
    assert tank.position != initial_position
    
    # Check that movement is in the expected direction (simplified)
    # Since we're moving by 2 units with a factor of 0.1, we expect 0.2 in each axis
    expected_x = initial_position[0] + 2.0 * 0.1
    expected_y = initial_position[1] + 2.0 * 0.1
    assert tank.position[0] == expected_x
    assert tank.position[1] == expected_y


def test_projectile_movement():
    """
    Test that projectile movement works correctly.
    
    This verifies the projectile movement logic.
    """
    # Create projectile with initial velocity
    projectile = Projectile(position=(1.0, 1.0), velocity=(0.5, 0.5))
    
    # Store initial position
    initial_position = projectile.position
    
    # Move projectile
    projectile.move(time_step=2.0)
    
    # Check that position has changed
    assert projectile.position != initial_position
    
    # Check that movement is calculated correctly
    # Expected new position = initial_position + velocity * time_step
    expected_x = initial_position[0] + projectile.velocity[0] * 2.0
    expected_y = initial_position[1] + projectile.velocity[1] * 2.0
    assert projectile.position[0] == expected_x
    assert projectile.position[1] == expected_y