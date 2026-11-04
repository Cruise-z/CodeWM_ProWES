"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule of the game.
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
    
    # Verify that all required components are initialized
    assert game._tank is not None
    assert game._projectile is None
    assert game._collision is not None
    assert game._state is not None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank(x=10.0, y=20.0)
    
    # Get initial position
    initial_pos = tank.get_position()
    assert initial_pos == (10.0, 20.0)
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Check new position
    new_pos = tank.get_position()
    assert new_pos == (15.0, 23.0)


def test_tank_firing():
    """Test that the Tank class can fire projectiles correctly."""
    tank = Tank()
    
    # Initially no projectile
    assert tank._last_fired_time == 0
    
    # Fire projectile
    projectile = tank.fire(current_time=100)
    
    # Should have created a projectile
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Last fired time should be updated
    assert tank._last_fired_time == 100
    
    # Try to fire again too soon (should not fire)
    next_projectile = tank.fire(current_time=150)
    assert next_projectile is None


def test_projectile_movement():
    """Test that the Projectile class moves correctly."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Get initial position
    initial_pos = projectile.get_position()
    assert initial_pos == (0.0, 0.0)
    
    # Move projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Check new position
    new_pos = projectile.get_position()
    assert new_pos == (5.0, 5.0)  # Default speed is 5.0


def test_collision_detection():
    """Test that the Collision class detects collisions properly."""
    collision = Collision(detection_radius=10.0)
    
    # Create a tank and projectile at close proximity
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=3.0, y=4.0)  # Distance = sqrt(3^2 + 4^2) = 5
    
    # Should detect collision (distance < detection radius)
    assert collision.detect(projectile, tank) is True
    
    # Move projectile further away
    projectile.move(dx=10.0, dy=10.0)  # Now distance = sqrt(13^2 + 14^2) = ~19
    
    # Should not detect collision (distance > detection radius)
    assert collision.detect(projectile, tank) is False


def test_game_state_management():
    """Test that the State class manages game state correctly."""
    state = State(max_time=1000, initial_health=100)
    
    # Initialize state
    state.initialize()
    
    # Check initial values
    assert state._current_time == 0
    assert state._player_health == 100
    assert state._game_over is False
    assert state._collision_count == 0
    
    # Update state
    state.update()
    assert state._current_time == 1
    
    # Update collision
    state.update_collision()
    assert state._collision_count == 1
    
    # Check if game should end (should not yet)
    assert state.should_end() is False
    
    # Set player health to zero
    state.set_player_health(0)
    assert state.should_end() is True


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a simple game."""
    # This test ensures all modules can be imported and work together
    game = Game()
    
    # Verify that all components are accessible and functional
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify projectile is None initially
    assert game._projectile is None
    
    # Verify tank can move
    original_pos = game._tank.get_position()
    game._tank.move(dx=1.0, dy=1.0)
    new_pos = game._tank.get_position()
    assert new_pos != original_pos