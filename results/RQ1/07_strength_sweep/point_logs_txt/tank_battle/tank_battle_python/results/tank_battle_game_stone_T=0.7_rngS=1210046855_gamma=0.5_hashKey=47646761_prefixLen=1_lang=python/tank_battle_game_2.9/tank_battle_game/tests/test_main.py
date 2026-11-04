"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection returns boolean.
    
    This verifies that the collision detection system returns
    a boolean value as expected by the game orchestration.
    """
    collision = Collision()
    
    # The detect method should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This verifies the basic runtime wiring of the game loop.
    """
    game = Game()
    
    # The run method should execute without raising exceptions
    result = game.run()
    
    # Verify the return value is as expected
    assert result == "Game is running"