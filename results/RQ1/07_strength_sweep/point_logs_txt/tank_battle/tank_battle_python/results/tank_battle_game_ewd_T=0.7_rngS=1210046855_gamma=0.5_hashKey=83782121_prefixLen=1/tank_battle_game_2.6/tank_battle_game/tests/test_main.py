"""
Protocol test for the tank battle game.

This test ensures the basic runtime wiring works correctly and validates
one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0)
    
    # Verify initial position
    pos = tank.get_position()
    assert pos == (0.0, 0.0)
    
    # Move tank
    tank.move(dx=1.0, dy=1.0)
    
    # Verify new position
    pos = tank.get_position()
    assert pos == (1.0, 1.0)


def test_tank_firing():
    """Test tank firing functionality."""
    tank = Tank(x=5.0, y=5.0)
    
    # Initially no projectile
    assert tank.can_fire(current_time=0.0) is True
    
    # Fire projectile
    projectile = tank.fire(current_time=0.0)
    assert isinstance(projectile, Projectile)
    assert projectile.get_position() == (5.0, 5.0)
    
    # Verify cooldown prevents immediate firing
    assert tank.can_fire(current_time=0.5) is False
    assert tank.can_fire(current_time=1.5) is True


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(x=0.0, y=0.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos == (0.0, 0.0)
    
    # Move projectile
    projectile.move(dx=1.0, dy=1.0)
    
    # Verify new position (with default speed of 5.0)
    pos = projectile.get_position()
    assert pos == (5.0, 5.0)


def test_collision_detection():
    """Test collision detection between projectile and tank."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)
    
    collision = Collision(detection_radius=1.0)
    
    # Verify collision is detected within radius
    assert collision.detect(projectile, tank) is True
    
    # Move projectile outside detection radius
    projectile.move(dx=2.0, dy=2.0)
    
    # Verify no collision
    assert collision.detect(projectile, tank) is False


def test_game_state_management():
    """Test basic game state management."""
    state = State(max_game_time=60.0, initial_health=100)
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.get_current_time() == 0.0
    assert state.is_game_over() is False
    assert state.get_collision_count() == 0
    assert state.get_player_health() == 100
    
    # Update state
    state.update(delta_time=10.0)
    
    # Verify updated state
    assert state.get_current_time() == 10.0
    
    # Simulate collision
    state.update_collision()
    
    # Verify collision count increased
    assert state.get_collision_count() == 1
    
    # Verify game is not over yet
    assert state.is_game_over() is False
    
    # Simulate game timeout
    state.update(delta_time=50.0)
    
    # Verify game is now over
    assert state.is_game_over() is True


def test_runtime_wiring():
    """Test that all components can be wired together and work together."""
    # Create all components
    tank = Tank(x=10.0, y=10.0)
    projectile = Projectile(x=10.0, y=10.0)
    collision = Collision(detection_radius=1.0)
    state = State(max_game_time=10.0, initial_health=100)
    
    # Verify each component works independently
    assert tank.get_position() == (10.0, 10.0)
    assert projectile.get_position() == (10.0, 10.0)
    assert collision.detect(projectile, tank) is True
    assert state.get_current_time() == 0.0
    
    # Verify they can be combined
    # Note: This is a simple integration test showing components can be instantiated
    # and their methods called without exceptions
    tank.move(dx=1.0, dy=1.0)
    projectile.move(dx=0.0, dy=1.0)
    state.update(delta_time=1.0)
    
    # Verify state changes happened correctly
    assert tank.get_position() == (11.0, 11.0)
    assert projectile.get_position() == (10.0, 15.0)
    assert state.get_current_time() == 1.0