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
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    assert game._projectile is None


def test_tank_movement():
    """
    Test basic tank movement functionality.
    
    This verifies one small core rule: tank movement updates position.
    """
    tank = Tank()
    
    # Store initial position
    initial_x = tank._x
    initial_y = tank._y
    
    # Move the tank
    tank.move()
    
    # Verify position has changed
    assert tank._x > initial_x
    assert tank._y > initial_y


def test_tank_firing():
    """
    Test basic tank firing functionality.
    
    This verifies one small core rule: tank can fire projectiles.
    """
    tank = Tank()
    
    # Initially tank should be able to fire
    assert tank.can_fire() == True
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify projectile was created
    assert isinstance(projectile, Projectile)
    
    # Verify tank can't fire immediately after
    assert tank.can_fire() == False


def test_projectile_movement():
    """
    Test basic projectile movement functionality.
    
    This verifies one small core rule: projectiles move when called.
    """
    projectile = Projectile(0.0, 0.0, 0.0)
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Verify position has changed
    new_x, new_y = projectile.get_position()
    assert new_x > initial_x
    assert new_y > initial_y


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This verifies one small core rule: collision detection works.
    """
    collision = Collision()
    projectile = Projectile(0.0, 0.0, 0.0)
    
    # Move projectile to a position where collision should occur
    for _ in range(25):  # Move beyond max distance
        projectile.move()
    
    # Check for collision
    result = collision.detect(projectile)
    
    # Verify collision was detected
    assert result == True


def test_game_state_update():
    """
    Test basic game state update functionality.
    
    This verifies one small core rule: game state can be updated.
    """
    state = State()
    
    # Store initial score
    initial_score = state.get_score()
    
    # Update game state
    state.update()
    
    # Verify score has increased
    assert state.get_score() > initial_score


def test_runtime_wiring():
    """
    Test basic runtime wiring of the game components.
    
    This ensures that all components can work together in a minimal setup.
    """
    # Create all components
    tank = Tank()
    projectile = Projectile(0.0, 0.0, 0.0)
    collision = Collision()
    state = State()
    
    # Verify they can be instantiated independently
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    
    # Verify the basic interaction flow
    # Tank can fire
    fired_projectile = tank.fire()
    assert fired_projectile is not None
    
    # Projectile can move
    initial_pos = fired_projectile.get_position()
    fired_projectile.move()
    new_pos = fired_projectile.get_position()
    assert new_pos != initial_pos
    
    # Collision detection works
    collision_result = collision.detect(fired_projectile)
    assert isinstance(collision_result, bool)
    
    # State can be updated
    state.update()
    assert isinstance(state.get_score(), int)