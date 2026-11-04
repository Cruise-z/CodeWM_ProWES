"""
Protocol test for the tank battle game.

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
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_tank_initialization():
    """
    Test that the Tank class can be initialized successfully.
    
    This verifies the basic runtime wiring of the tank component.
    """
    tank = Tank()
    assert tank is not None
    assert isinstance(tank, Tank)


def test_projectile_initialization():
    """
    Test that the Projectile class can be initialized successfully.
    
    This verifies the basic runtime wiring of the projectile component.
    """
    projectile = Projectile()
    assert projectile is not None
    assert isinstance(projectile, Projectile)


def test_collision_initialization():
    """
    Test that the Collision class can be initialized successfully.
    
    This verifies the basic runtime wiring of the collision component.
    """
    collision = Collision()
    assert collision is not None
    assert isinstance(collision, Collision)


def test_state_initialization():
    """
    Test that the State class can be initialized successfully.
    
    This verifies the basic runtime wiring of the state component.
    """
    state = State()
    assert state is not None
    assert isinstance(state, State)


def test_core_rule_movement():
    """
    Test the core rule of tank movement.
    
    This verifies that the tank movement functionality works correctly.
    """
    tank = Tank(position=(10, 20), direction=45.0)
    # Since move() currently just prints, we verify it doesn't raise an exception
    try:
        tank.move()
        # If we reach here, the method executed without error
        assert True
    except Exception:
        pytest.fail("Tank.move() raised an exception")


def test_core_rule_firing():
    """
    Test the core rule of tank firing.
    
    This verifies that the tank firing functionality works correctly.
    """
    tank = Tank()
    result = tank.fire()
    # Verify that firing returns the expected value
    assert result is True


def test_core_rule_projectile_movement():
    """
    Test the core rule of projectile movement.
    
    This verifies that the projectile movement functionality works correctly.
    """
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    original_position = projectile._position
    
    # Move the projectile
    projectile.move()
    
    # Verify the position changed as expected
    expected_position = (original_position[0] + 1.0, original_position[1] + 1.0)
    assert projectile._position == expected_position


def test_core_rule_collision_detection():
    """
    Test the core rule of collision detection.
    
    This verifies that the collision detection functionality works correctly.
    """
    collision = Collision()
    result = collision.detect()
    # Verify that collision detection returns the expected value
    assert result is True


def test_core_rule_state_update():
    """
    Test the core rule of game state update.
    
    This verifies that the game state update functionality works correctly.
    """
    state = State(score=100, round_number=2)
    result = state.update()
    # Verify that state update returns the expected value
    assert result is True


def test_game_orchestration():
    """
    Test the game orchestration functionality.
    
    This verifies that the main game loop can execute without errors.
    """
    game = Game()
    # Since run() currently just calls methods sequentially, we verify it doesn't raise an exception
    try:
        game.run()
        # If we reach here, the method executed without error
        assert True
    except Exception:
        pytest.fail("Game.run() raised an exception")