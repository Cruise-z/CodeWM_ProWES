"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """
    Test that the Game class initializes correctly.
    
    Verifies that all required components are properly instantiated
    when creating a new Game instance.
    """
    # Create a new game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement() -> None:
    """
    Test that the Tank class can move correctly.
    
    This test focuses on the core rule of tank movement.
    """
    # Create a tank at origin
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify position changed as expected
    assert tank.x == initial_x + 0.1
    assert tank.y == initial_y + 0.1


def test_projectile_creation() -> None:
    """
    Test that Projectiles are created correctly when firing.
    
    This verifies the core rule of projectile creation from tank firing.
    """
    # Create a tank
    tank = Tank(x=1.0, y=1.0, direction=45.0)
    
    # Fire projectile
    projectile = tank.fire()
    
    # Verify projectile was created with correct properties
    assert projectile is not None
    assert projectile.x == 1.0
    assert projectile.y == 1.0
    assert projectile.direction == 45.0
    assert projectile.speed == 2.0


def test_collision_detection() -> None:
    """
    Test that collision detection works correctly.
    
    This verifies one small core rule of collision detection.
    """
    # Create a tank and projectile at known positions
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.5, y=0.5, direction=0.0)
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect(tank, projectile)
    
    # Should detect collision since distance is less than collision_distance
    # Distance = sqrt(0.5^2 + 0.5^2) = sqrt(0.5) ≈ 0.707 < 1.0
    assert result is True


def test_game_state_update() -> None:
    """
    Test that game state updates correctly.
    
    This verifies the core rule of game state management.
    """
    # Create game components
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    state = State()
    
    # Update state
    state.update(tank, projectile)
    
    # Verify state was updated
    assert state.score == 1
    assert state.game_over is False
    
    # Test game over condition
    state.score = 11
    state.update(tank, projectile)
    assert state.game_over is True