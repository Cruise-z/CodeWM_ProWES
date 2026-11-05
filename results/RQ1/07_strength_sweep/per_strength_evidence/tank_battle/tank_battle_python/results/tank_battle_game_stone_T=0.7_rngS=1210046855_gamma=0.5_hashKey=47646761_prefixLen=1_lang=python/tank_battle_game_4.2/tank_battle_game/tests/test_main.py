"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    assert isinstance(game, Game)


def test_tank_initialization():
    """
    Test that the Tank class can be initialized without errors.
    
    This verifies the basic runtime wiring of the tank component.
    """
    tank = Tank()
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """
    Test that the Projectile class can be initialized without errors.
    
    This verifies the basic runtime wiring of the projectile component.
    """
    projectile = Projectile()
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """
    Test that the Collision class can be initialized without errors.
    
    This verifies the basic runtime wiring of the collision component.
    """
    collision = Collision()
    assert isinstance(collision, Collision)


def test_state_initialization():
    """
    Test that the State class can be initialized without errors.
    
    This verifies the basic runtime wiring of the state component.
    """
    state = State()
    assert isinstance(state, State)


def test_core_rule_collision_detection_returns_boolean():
    """
    Test that the collision detection returns a boolean value.
    
    This tests one small core rule of the game mechanics.
    """
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_core_rule_state_update_changes_round():
    """
    Test that state update increments the round number.
    
    This tests one small core rule of the game mechanics.
    """
    state = State()
    initial_round = state.get_round_number()
    state.update()
    updated_round = state.get_round_number()
    assert updated_round == initial_round + 1


def test_game_components_are_properly_assigned():
    """
    Test that Game properly assigns all its components.
    
    This verifies the proper wiring of components within the Game class.
    """
    game = Game()
    
    # Verify that all expected components are present
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that components are instances of their respective classes
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)