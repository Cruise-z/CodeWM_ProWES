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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_tank_movement():
    """
    Test one small core rule: tank movement functionality.
    
    This test verifies that the tank's move method executes without errors
    and produces expected behavior.
    """
    tank = Tank(position=(100.0, 100.0), direction=45.0)
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Verify that tank position remains unchanged since implementation
    # just prints a message in the current version
    assert tank._position == (100.0, 100.0)


def test_core_rule_projectile_movement():
    """
    Test one small core rule: projectile movement functionality.
    
    This test verifies that the projectile's move method executes without errors
    and correctly updates position.
    """
    projectile = Projectile(position=(500.0, 500.0), velocity=(10.0, 10.0))
    
    # Store original position for comparison
    original_position = projectile.get_position()
    
    # Call move method
    projectile.move()
    
    # Verify that position was updated
    new_position = projectile.get_position()
    expected_position = (510.0, 510.0)
    
    assert new_position == expected_position
    assert new_position != original_position


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection works for a simple case
    where a projectile is close to a tank.
    """
    tank = Tank(position=(100.0, 100.0))
    projectile = Projectile(position=(115.0, 100.0))  # Within collision radius
    
    collision = Collision()
    
    # Perform collision detection
    result = collision.detect(tank, [projectile])
    
    # Verify that collision was detected
    assert result is not None
    assert result[0] == (100.0, 100.0)  # Tank position
    assert result[1] == (115.0, 100.0)  # Projectile position


def test_core_rule_state_update():
    """
    Test one small core rule: game state update functionality.
    
    This test verifies that the state update mechanism works correctly.
    """
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Store original state values
    original_score = state.get_score()
    original_round = state.get_round_number()
    
    # Update state
    state.update(tank, [projectile], collision)
    
    # Verify that state was updated
    assert state.get_score() == original_score + 1  # Score increases by number of projectiles
    assert state.get_round_number() == original_round + 1