"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game implementation.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization() -> None:
    """
    Test that the Game class can be initialized properly.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_tank_movement() -> None:
    """
    Test that the Tank class can move properly.
    
    This verifies one small core rule related to tank movement.
    """
    # Create a tank instance
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = tank.x
    initial_y = tank.y
    
    # Move the tank
    tank.move(distance=1.0)
    
    # Verify that the tank moved
    assert tank.x > initial_x
    assert tank.y > initial_y


def test_projectile_movement() -> None:
    """
    Test that the Projectile class can move properly.
    
    This verifies one small core rule related to projectile movement.
    """
    # Create a projectile instance
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Store initial position
    initial_x = projectile.x
    initial_y = projectile.y
    
    # Move the projectile
    projectile.move()
    
    # Verify that the projectile moved
    assert projectile.x > initial_x
    assert projectile.y > initial_y


def test_collision_detection() -> None:
    """
    Test that the Collision class can detect collisions properly.
    
    This verifies one small core rule related to collision detection.
    """
    # Create a tank and projectile at the same position
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=0.0, y=0.0, direction=0.0)
    
    # Create a collision detector
    collision = Collision()
    
    # Verify that collision is detected
    assert collision.detect(tank, projectile) is True


def test_game_state_update() -> None:
    """
    Test that the State class can update game state properly.
    
    This verifies one small core rule related to game state updates.
    """
    # Create a tank and projectile
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    projectile = Projectile(x=1.0, y=1.0, direction=0.0)
    
    # Create a state handler
    state = State()
    
    # Store initial score
    initial_score = state.score
    
    # Update the game state
    state.update(tank, projectile)
    
    # Verify that the score increased
    assert state.score == initial_score + 1


def test_tank_firing() -> None:
    """
    Test that the Tank class can fire projectiles properly.
    
    This verifies one small core rule related to tank firing.
    """
    # Create a tank instance
    tank = Tank(x=0.0, y=0.0, direction=0.0)
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was created
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Verify that the tank cannot fire again immediately
    assert tank.can_fire() is False


def test_game_run_integration() -> None:
    """
    Test that the Game class can run without errors.
    
    This verifies the basic runtime wiring by running a single iteration.
    """
    # Create a game instance
    game = Game()
    
    # Run the game once - this should not raise any exceptions
    # Note: This test doesn't verify actual gameplay behavior,
    # just that the components can work together without crashing
    try:
        # Call run once to ensure no exceptions occur
        game.run()
        # If we reach here, the integration works
        assert True
    except Exception as e:
        # If an exception occurs, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")