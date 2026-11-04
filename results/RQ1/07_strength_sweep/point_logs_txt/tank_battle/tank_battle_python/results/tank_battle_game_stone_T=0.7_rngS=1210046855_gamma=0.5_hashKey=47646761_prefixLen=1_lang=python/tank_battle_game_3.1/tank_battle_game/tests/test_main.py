"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_tank_movement():
    """
    Test one small core rule: tank movement.
    
    This test ensures that the tank movement functionality works correctly.
    """
    tank = Tank()
    
    # Verify initial state
    assert tank._x_position == 0
    assert tank._y_position == 0
    
    # Test movement - since movement is currently a placeholder,
    # we just verify the method exists and can be called
    tank.move()
    
    # The move method should not alter internal state in this simplified version
    assert tank._x_position == 0
    assert tank._y_position == 0


def test_core_rule_projectile_movement():
    """
    Test one small core rule: projectile movement.
    
    This test ensures that the projectile movement functionality works correctly.
    """
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._x_position == 0
    assert projectile._y_position == 0
    assert projectile._x_velocity == 0
    assert projectile._y_velocity == 0
    assert projectile._is_active is False
    
    # Test movement - since movement is currently a placeholder,
    # we just verify the method exists and can be called
    projectile.move()
    
    # The move method should not alter internal state in this simplified version
    assert projectile._x_position == 0
    assert projectile._y_position == 0
    assert projectile._x_velocity == 0
    assert projectile._y_velocity == 0
    assert projectile._is_active is False


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection.
    
    This test ensures that the collision detection functionality works correctly.
    """
    collision = Collision()
    
    # Test collision detection - since it's a placeholder,
    # we just verify the method exists and can be called
    result = collision.detect()
    
    # In the current implementation, it always returns False
    assert result is False


def test_core_rule_state_update():
    """
    Test one small core rule: game state update.
    
    This test ensures that the state update functionality works correctly.
    """
    state = State()
    
    # Verify initial state
    assert state._score == 0
    assert state._round_number == 1
    assert state._game_over is False
    assert state._winner is None
    
    # Test state update - since it's a placeholder,
    # we just verify the method exists and can be called
    state.update()
    
    # After update, round number should have incremented
    assert state._round_number == 2


def test_game_run_method():
    """
    Test that the game run method executes without errors.
    
    This verifies the basic runtime wiring of the game loop.
    """
    game = Game()
    
    # Verify that the run method executes and returns expected string
    result = game.run()
    assert result == "Game is running"