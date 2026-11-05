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
    
    # Should have fired and returned a projectile
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert tank._last_fired_time == 100
    
    # Try to fire again too soon - should not fire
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
    assert new_pos == (5.0, 5.0)  # Speed is 5.0


def test_collision_detection():
    """Test that the Collision class detects collisions properly."""
    collision = Collision(detection_radius=10.0)
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=6.0, y=8.0)  # Distance = sqrt(36+64) = 10
    
    # Should detect collision since distance equals detection radius
    assert collision.detect(projectile, tank) is True
    
    # Move projectile further away
    projectile.move(dx=1.0, dy=1.0)  # Now at (11, 13), distance = sqrt(121+169) = ~17.2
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
    """Test that all components can be wired together and work as expected."""
    # Create all components
    tank = Tank(x=50.0, y=50.0)
    projectile = Projectile(x=50.0, y=50.0)
    collision = Collision(detection_radius=10.0)
    state = State(max_time=100, initial_health=100)
    
    # Simulate a simple game scenario
    # Move tank
    tank.move(dx=10.0, dy=10.0)
    assert tank.get_position() == (60.0, 60.0)
    
    # Fire projectile
    fired_projectile = tank.fire(current_time=100)
    assert fired_projectile is not None
    
    # Move projectile
    fired_projectile.move(dx=0.0, dy=1.0)
    assert fired_projectile.get_position() == (60.0, 65.0)
    
    # Detect collision
    collision_detected = collision.detect(fired_projectile, tank)
    assert collision_detected is True
    
    # Update state
    state.update_collision()
    assert state.get_collision_count() == 1
    
    # Check game over condition
    state.set_player_health(0)
    assert state.should_end() is True