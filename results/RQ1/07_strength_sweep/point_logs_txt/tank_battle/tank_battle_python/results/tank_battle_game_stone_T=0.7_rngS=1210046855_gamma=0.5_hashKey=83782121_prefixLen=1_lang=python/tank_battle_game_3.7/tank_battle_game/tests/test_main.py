"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test basic tank movement functionality."""
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Move forward
    new_pos = tank.move(1.0)
    assert new_pos == (0.0, 5.0)  # Moving forward along Y-axis
    
    # Turn and move
    tank.turn(90.0)  # Turn 90 degrees clockwise
    new_pos = tank.move(1.0)
    assert new_pos == (5.0, 5.0)  # Moving forward along X-axis


def test_projectile_activation():
    """Test projectile activation and movement."""
    projectile = Projectile()
    
    # Activate projectile
    projectile.activate(10.0, 10.0, 0.0)
    assert projectile.active is True
    assert projectile.position == (10.0, 10.0)
    
    # Move projectile
    new_pos = projectile.move()
    assert new_pos == (10.0, 20.0)  # Moving forward along Y-axis


def test_collision_detection():
    """Test basic collision detection between objects."""
    collision = Collision()
    
    # Create two objects with known positions
    tank1 = Tank(x=0.0, y=0.0)
    tank2 = Tank(x=5.0, y=5.0)
    
    # Check collision (should be true since distance is less than threshold)
    result = collision.detect(tank1, tank2, threshold=10.0)
    assert result is True
    
    # Check collision with larger distance (should be false)
    tank3 = Tank(x=0.0, y=0.0)
    tank4 = Tank(x=15.0, y=15.0)
    result = collision.detect(tank3, tank4, threshold=10.0)
    assert result is False


def test_state_management():
    """Test basic game state management."""
    state = State()
    
    # Update state with hit action
    state.update("tank1", "hit")
    
    # Check score and health
    assert state.get_score("tank1") == 10
    assert state.get_health("tank1") == 90
    
    # Update with destroy action
    state.update("tank1", "destroy")
    
    # Check final state
    assert state.get_score("tank1") == 60
    assert state.get_health("tank1") == 0


def test_game_run():
    """Test that the game can be run without errors."""
    game = Game()
    
    # This should not raise any exceptions
    result = game.run()
    
    # Verify return value
    assert result == "Game is running"