"""
Protocol test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed (simple validation)
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_tank_firing():
    """Test basic tank firing functionality."""
    tank = Tank()
    
    # Fire the tank and verify it returns True
    result = tank.fire()
    assert result is True


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0, velocity_x=1.0, velocity_y=1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move(delta_time=1.0)
    
    # Verify position changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_projectile_interaction():
    """Test basic projectile interaction functionality."""
    projectile = Projectile()
    
    # Interact with environment and verify it returns True
    result = projectile.interact()
    assert result is True


def test_collision_detection():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Test collision detection with objects that should collide
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    
    result = collision.detect(
        tank_position=tank_pos,
        projectile_position=proj_pos,
        tank_radius=1.0,
        projectile_radius=0.5
    )
    
    # Should detect collision since distance is less than sum of radii
    assert result is True


def test_game_state_update():
    """Test basic game state update functionality."""
    state = State()
    
    # Initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    
    # Update state with a hit event
    state.update(event="hit")
    
    # Verify state updated correctly
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["health"] == 95


def test_runtime_wiring():
    """Test that all modules can be imported and used together."""
    # Import and instantiate all components
    game = Game()
    
    # Verify we can call methods without errors
    # Note: Actual execution would require more complex setup
    # but we're just checking that imports and basic instantiation work
    
    assert game is not None
    assert game.tank is not None
    assert game.projectile is not None
    assert game.collision is not None
    assert game.state is not None