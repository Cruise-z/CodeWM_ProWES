"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    # Check that all required components are initialized
    assert isinstance(game.tank, Tank)
    assert game.projectile is None
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_tank_movement():
    """Test that the tank moves correctly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Check that position has changed
    assert tank.x == initial_x + 1.0
    assert tank.y == initial_y


def test_tank_firing():
    """Test that the tank can fire projectiles correctly."""
    tank = Tank()
    
    # Fire when ready
    projectile = tank.fire()
    
    # Check that projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    assert projectile.x == 0.0  # Tank's initial x position
    assert projectile.y == 0.0  # Tank's initial y position
    
    # Check that fire cooldown is set
    assert tank.fire_cooldown == 10


def test_projectile_movement():
    """Test that the projectile moves correctly."""
    projectile = Projectile(0.0, 0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    assert projectile.x == initial_x + projectile.speed
    assert projectile.y == initial_y


def test_collision_detection():
    """Test that collision detection works correctly."""
    collision = Collision()
    tank = Tank()
    projectile = Projectile(tank.x, tank.y)
    
    # Check collision when close
    assert collision.detect(projectile, tank) is True
    
    # Move projectile away and check no collision
    projectile.x = 10.0
    projectile.y = 10.0
    assert collision.detect(projectile, tank) is False


def test_game_state_updates():
    """Test that game state updates correctly."""
    state = State()
    
    # Check initial state
    assert state.score == 0
    assert state.health == 100
    assert state.game_over is False
    assert state.winner is None
    
    # Update with hit event
    state.update("hit")
    assert state.health == 90
    assert state.score == 0  # Score doesn't change on hit
    
    # Update with tick event
    state.update("tick")
    assert state.score == 1
    
    # Check game over conditions
    state.health = 0
    state.update("hit")
    assert state.game_over is True
    assert state.winner == "enemy"