"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    # Check that all required components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the Tank can move."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank._x > initial_x


def test_projectile_movement():
    """Test that the Projectile can move."""
    projectile = Projectile()
    
    # Set initial position and direction
    projectile.set_position(0.0, 0.0)
    projectile.set_direction(1.0)
    projectile._active = True
    
    # Store initial position
    initial_x = projectile._x
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile._x > initial_x


def test_collision_detection():
    """Test that Collision can detect simple collisions."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile()
    
    # Set projectile to be active and at a known position
    projectile.set_position(0.0, 0.0)
    projectile._active = True
    
    # Test collision detection when projectile is at tank position
    result = collision.detect(tank, projectile)
    
    # Should detect a collision since both are at origin
    assert result is True


def test_state_update():
    """Test that State can update based on collision."""
    state = State()
    
    # Check initial score
    assert state.get_score() == 0
    
    # Update state with a collision
    state.update(True)
    
    # Score should have increased
    assert state.get_score() == 1


def test_runtime_wiring():
    """Test that the main components can work together."""
    # Create all components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Simulate a basic game tick
    tank.move()
    
    # Fire projectile (this sets the projectile to active)
    if tank.can_fire():
        tank.fire(projectile)
        projectile._active = True
    
    # Move projectile
    projectile.move()
    
    # Detect collision
    collision_result = collision.detect(tank, projectile)
    
    # Interact with projectile (deactivate it)
    projectile.interact(collision_result)
    
    # Update state
    state.update(collision_result)
    
    # Verify that everything worked without errors
    assert tank._x > 0
    assert projectile._x > 0
    assert state.get_score() >= 0