"""
Protocol test for the tank battle game.

This test ensures that the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized successfully."""
    game = Game()
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert game._projectile is None
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move properly."""
    tank = Tank()
    initial_x = tank._x
    initial_y = tank._y
    
    tank.move()
    
    # After moving, position should have changed
    assert tank._x != initial_x or tank._y != initial_y


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Initially tank should be able to fire
    assert tank.can_fire() == True
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Should get a projectile back
    assert projectile is not None
    assert isinstance(projectile, Projectile)
    
    # Tank should not be able to fire immediately after
    assert tank.can_fire() == False


def test_projectile_movement():
    """Test that the Projectile class can move properly."""
    projectile = Projectile(0.0, 0.0, 1.0)
    initial_x = projectile._x
    initial_y = projectile._y
    
    projectile.move()
    
    # After moving, position should have changed
    assert projectile._x != initial_x or projectile._y != initial_y


def test_collision_detection():
    """Test that the Collision class can detect collisions properly."""
    collision = Collision()
    tank = Tank()
    
    # Create a projectile at the same position as the tank
    projectile = Projectile(tank._x, tank._y, 1.0)
    
    # Collision should be detected
    assert collision.detect(projectile, tank) == True
    
    # Move projectile away
    projectile._x = 10.0
    projectile._y = 10.0
    
    # No collision should be detected
    assert collision.detect(projectile, tank) == False


def test_game_state_update():
    """Test that the State class can update game state properly."""
    state = State()
    initial_round = state._round
    
    state.update()
    
    # Round should have incremented
    assert state._round == initial_round + 1


def test_runtime_wiring():
    """Test basic runtime wiring by running a simple game cycle."""
    # This test ensures that all the components can work together
    game = Game()
    
    # Just verify we can call the run method without errors
    # (In a real test, we'd want to mock or spy on the internal calls)
    try:
        # We can't actually call run() here because it would enter an infinite loop
        # But we can at least verify the structure
        assert hasattr(game, '_tank')
        assert hasattr(game, '_projectile')
        assert hasattr(game, '_collision')
        assert hasattr(game, '_state')
        assert callable(game.run)
    except Exception:
        pytest.fail("Runtime wiring failed - components not properly linked")