"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as required by the protocol.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """
    Test basic tank movement functionality.
    
    This verifies one small core rule: tank movement.
    """
    tank = Tank(x=0.0, y=0.0)
    
    # Verify initial position
    pos = tank.get_position()
    assert pos == (0.0, 0.0)
    
    # Move the tank
    tank.move(dx=5.0, dy=3.0)
    
    # Verify new position
    pos = tank.get_position()
    assert pos == (5.0, 3.0)


def test_projectile_creation_and_movement():
    """
    Test projectile creation and movement.
    
    This verifies one small core rule: projectile behavior.
    """
    tank = Tank(x=10.0, y=10.0)
    projectile = Projectile(x=10.0, y=10.0)
    
    # Verify initial position
    pos = projectile.get_position()
    assert pos == (10.0, 10.0)
    
    # Move the projectile
    projectile.move(dx=2.0, dy=2.0)
    
    # Verify new position
    pos = projectile.get_position()
    assert pos == (12.0, 12.0)


def test_collision_detection():
    """
    Test collision detection between projectile and tank.
    
    This verifies one small core rule: collision logic.
    """
    tank = Tank(x=0.0, y=0.0)
    projectile = Projectile(x=0.5, y=0.5)
    
    collision = Collision()
    
    # Verify collision is detected (within collision distance)
    result = collision.detect(projectile, tank)
    assert result is True
    
    # Test with larger distance (should not collide)
    projectile2 = Projectile(x=2.0, y=2.0)
    result = collision.detect(projectile2, tank)
    assert result is False


def test_game_state_management():
    """
    Test basic game state management.
    
    This verifies one small core rule: game state updates.
    """
    state = State()
    
    # Verify initial state
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Initialize the state
    state.initialize()
    
    # Verify reset state
    assert state.is_game_over() is False
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Modify state
    state.add_score(100)
    state.set_game_over(True)
    
    # Verify modified state
    assert state.get_score() == 100
    assert state.is_game_over() is True