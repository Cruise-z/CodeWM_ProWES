"""
Protocol test for the tank battle game.

This module contains the protocol-compliant test that verifies the basic
runtime wiring and one small core rule of the tank battle game.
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
    
    # Verify all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move()
    
    # Verify position changed
    assert tank.x != initial_x or tank.y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire projectiles."""
    tank = Tank()
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify firing flag was reset
    assert not tank.can_fire()


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0, 1.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify position changed
    assert projectile.x != initial_x or projectile.y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    tank = Tank()
    projectile = Projectile(tank.x, tank.y, 1.0)
    
    # Create collision detector
    collision = Collision()
    
    # Verify collision detected when tank and projectile are at same position
    result = collision.detect(tank, projectile)
    assert result is True


def test_game_state_management():
    """Test that the State class manages game state properly."""
    state = State()
    
    # Initialize state
    state.initialize()
    
    # Verify initial state
    assert state.score == 0
    assert state.game_over is False
    
    # Update score
    state.update_score()
    assert state.score == 1
    
    # Check game over status
    assert state.is_game_over() is False


def test_runtime_wiring():
    """Test that all components can work together as a system."""
    # Create game instance
    game = Game()
    
    # Verify all components are correctly wired
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None
    
    # Verify game can be instantiated without errors
    assert game is not None