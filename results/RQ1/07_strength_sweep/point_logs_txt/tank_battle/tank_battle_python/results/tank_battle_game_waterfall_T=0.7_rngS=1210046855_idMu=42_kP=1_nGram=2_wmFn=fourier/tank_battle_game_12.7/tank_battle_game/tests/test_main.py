"""
Protocol test for the tank battle game.

This module contains the minimal protocol test that verifies
the basic runtime wiring and one small core rule of the game.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object can be initialized successfully."""
    game = Game()
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that tank movement updates position correctly."""
    tank = Tank(x=0.0, y=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_creation_and_movement():
    """Test that projectile creation and movement works correctly."""
    tank = Tank(x=5.0, y=5.0)
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection():
    """Test that collision detection works for a simple case."""
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)  # Close enough to collide
    
    collision = Collision()
    
    # Check if collision is detected
    result = collision.detect(tank, projectile)
    
    # Verify collision was detected
    assert result is True


def test_game_state_update():
    """Test that game state updates correctly."""
    tank = Tank()
    projectile = Projectile(x=10.0, y=10.0)  # Active projectile
    
    state = State()
    
    # Update game state
    state.update(tank, projectile)
    
    # Verify state was updated (score should increase)
    assert state.score == 1


def test_runtime_wiring():
    """Test that the main runtime components can work together."""
    # Create game instance
    game = Game()
    
    # Run one iteration of the game loop
    # This should not raise any exceptions
    game.run()
    
    # Verify game components still exist
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)